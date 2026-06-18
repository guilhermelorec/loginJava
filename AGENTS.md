# AGENTS.md

## Cursor Cloud specific instructions

### What this is
A small **Java (JDK 21) console application** for user registration and login, with Portuguese UI text. It is an IntelliJ-style project with **no build tool** (no Maven/Gradle), **no tests**, and **no linter**. Source lives in `Login/src` (`View.CadastroApp` is the `main` entry point); it persists users to a **PostgreSQL** database via JDBC.

### Required services
- **PostgreSQL** (database `login`, table `usuario`). Connection settings are hardcoded in `Login/src/Utils/Conexao.java`: host `localhost:5432`, user `postgres`, password `guilherme77`. The PostgreSQL **server package is preinstalled in the VM snapshot**, but the cluster is **not auto-started** — start it each session:
  ```bash
  sudo pg_ctlcluster 16 main start
  ```
  The `login` database and `usuario` table already exist in the snapshot. If they are ever missing, recreate with:
  ```bash
  sudo -u postgres psql -c "ALTER USER postgres WITH PASSWORD 'guilherme77';"
  sudo -u postgres createdb login
  sudo -u postgres psql -d login -c "CREATE TABLE IF NOT EXISTS usuario (id SERIAL PRIMARY KEY, nome VARCHAR(255), cpf VARCHAR(20), email VARCHAR(255), senha VARCHAR(255));"
  ```

### Dependency
The only external dependency is the PostgreSQL JDBC driver. The update script downloads it to `$HOME/postgresql-42.7.7.jar`. (The `.idea` config references it at `../postgresql-42.7.7.jar`, i.e. `/postgresql-42.7.7.jar`, which is not writable in this VM — use the `$HOME` copy for command-line builds/runs.)

### Build and run
There is no build/lint/test tooling. Compile and run from the repo root:
```bash
# Compile
mkdir -p out/production/Login
javac -d out/production/Login \
  Login/src/Utils/Conexao.java Login/src/Model/Usuario.java \
  Login/src/DAO/UsuarioDAO.java Login/src/View/CadastroApp.java

# Run (interactive console menu; reads from stdin)
java -cp "out/production/Login:$HOME/postgresql-42.7.7.jar" View.CadastroApp
```
The app is an interactive menu: `1` = login, `2` = register (nome, CPF, email, senha), `0` = exit. It blocks on stdin, so pipe input for non-interactive runs, e.g.:
```bash
printf '2\nNome\n00000000000\na@b.com\npass\n1\na@b.com\npass\n0\n' | \
  java -cp "out/production/Login:$HOME/postgresql-42.7.7.jar" View.CadastroApp
```
