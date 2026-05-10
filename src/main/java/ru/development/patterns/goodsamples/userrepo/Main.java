package ru.development.patterns.goodsamples.userrepo;

public class Main {

    public static void main(String[] args) {
        UserRepository mySqlRepo = new MySQLUserRepo();
        UserRepository postgresRepo = new PostgresUserRepo();

        UserReport reportMySql = new UserReport(mySqlRepo);
        reportMySql.generate(1);
        UserReport reportPostgres = new UserReport(postgresRepo);
        reportPostgres.generate(1);
    }
}
