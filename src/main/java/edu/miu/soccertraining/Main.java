
package edu.miu.soccertraining;

import edu.miu.database.DatabaseConnection;

public class Main {

    public static void main(String[] args) {

        DatabaseConnection.initializeDatabase();

        System.out.println("Soccer Training Manager started!");
    }
}
