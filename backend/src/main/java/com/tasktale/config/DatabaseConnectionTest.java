package com.tasktale.config;
import java.sql.Connection;
public class DatabaseConnectionTest {
    public static void main(String[] args){
        try(Connection con=DatabaseConfig.getConnection()){
            if(con!=null){
                System.out.println("succcessfull!");
            }
           

        }catch(Exception e){
            System.out.println(e);
        }
    }
}
