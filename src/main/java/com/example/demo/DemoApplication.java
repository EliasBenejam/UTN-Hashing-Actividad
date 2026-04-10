package com.example.demo;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.HexFormat;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        String password = "utn_2026";
        
        System.out.println("\n" + "=".repeat(40));
        System.out.println("   TAREA A: COMPARATIVA DE ALGORITMOS");
        System.out.println("=".repeat(40));

        MessageDigest md = MessageDigest.getInstance("MD5");
        String hashMD5_1 = HexFormat.of().formatHex(md.digest(password.getBytes()));
        String hashMD5_2 = HexFormat.of().formatHex(md.digest(password.getBytes()));
        System.out.println("[MD5] Intento 1: " + hashMD5_1);
        System.out.println("[MD5] Intento 2: " + hashMD5_2);
        System.out.println("> Observación: Son idénticos porque MD5 es determinista y no usa salt por defecto.");

        int[] rounds = {4, 10, 15};
        for (int r : rounds) {
            BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder(r);
            long inicio = System.currentTimeMillis();
            String bHash = bcrypt.encode(password);
            long fin = System.currentTimeMillis();
            System.out.println("[BCrypt] Rounds: " + r + " | Tiempo: " + (fin - inicio) + "ms | Hash: " + bHash);
        }

        Argon2PasswordEncoder argon2 = Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
        System.out.println("[Argon2] Hash resultante: " + argon2.encode(password));


        System.out.println("\n" + "=".repeat(40));
        System.out.println("   TAREA B: SALT Y PEPPER MANUAL");
        System.out.println("=".repeat(40));

        String pepper = "CBA_VILLA_MARIA_2026_SECRET"; 
        
        byte[] saltBytes = new byte[16];
        new SecureRandom().nextBytes(saltBytes);
        String saltHex = HexFormat.of().formatHex(saltBytes);
        
        String concatenado = password + saltHex + pepper;
        
        MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
        String finalHash = HexFormat.of().formatHex(sha256.digest(concatenado.getBytes()));
        
        System.out.println("SIMULACIÓN DE REGISTRO:");
        System.out.println("Usuario: Elias_Programacion");
        System.out.println("Salt (Se guarda en DB): " + saltHex);
        System.out.println("Hash Final (Se guarda en DB): " + finalHash);
        System.out.println("> Nota: El Pepper se usó pero NO se guarda en la base de datos.");
    }
}