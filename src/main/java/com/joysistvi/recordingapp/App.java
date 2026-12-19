package com.joysistvi.recordingapp;

import com.joysistvi.recordingapp.cliview.AlbumView;
import com.joysistvi.recordingapp.cliview.ArtistView;
import com.joysistvi.recordingapp.cliview.SongView;
import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.repository.AlbumRepository;
import com.joysistvi.recordingapp.repository.AlbumRepositoryImpl;
import com.joysistvi.recordingapp.repository.ArtistRepository;
import com.joysistvi.recordingapp.repository.ArtistRepositoryImpl;
import com.joysistvi.recordingapp.repository.SongRepository;
import com.joysistvi.recordingapp.repository.SongRepositoryImpl;
import com.joysistvi.recordingapp.service.AlbumService;
import com.joysistvi.recordingapp.service.AlbumServiceImpl;
import com.joysistvi.recordingapp.service.ArtistService;
import com.joysistvi.recordingapp.service.ArtistServiceImpl;
import com.joysistvi.recordingapp.service.SongService;
import com.joysistvi.recordingapp.service.SongServiceImpl;

import java.util.Scanner;

// Starting point
public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DbConnection db = new DbConnection();

        // Repositories
        ArtistRepository artistRepository = new ArtistRepositoryImpl(db);
        AlbumRepository albumRepository = new AlbumRepositoryImpl(db);
        SongRepository songRepository = new SongRepositoryImpl(db);

        // Services
        ArtistService artistService = new ArtistServiceImpl(artistRepository);
        AlbumService albumService = new AlbumServiceImpl(albumRepository, artistRepository);
        SongService songService = new SongServiceImpl(songRepository, albumRepository);

        // CLI Views
        ArtistView artistView = new ArtistView(artistService, scanner);
        AlbumView albumView = new AlbumView(albumService, scanner);
        SongView songView = new SongView(songService, scanner);

        while (true) {
            System.out.println("\n=== Recording Studio Application ===");
            System.out.println("1. Manage Artists");
            System.out.println("2. Manage Albums");
            System.out.println("3. Manage Songs");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> artistView.handleMenu();
                case "2" -> albumView.handleMenu();
                case "3" -> songView.handleMenu();
                case "0" -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}

/*
===============================================================================
                             Build &  Wiring Order (Bottom-Up)
===============================================================================

    Model
    │
    ▼
    Repository
     │
     ▼
    Service
     │
     ▼
    View
     │
     ▼
    Main Application (App)


===============================================================================
                    DATA FLOW (Top-Down)
===============================================================================

REQUEST FLOW (DML: Save / Insert / Update / Delete)

User/App
  ↓
View
  ↓
Service
  ↓
Repository (DAO)
  ↓
Database


RESPONSE FLOW (Retrieve / Search)

Database
  ↓
Repository (DAO)
  ↓
Service
  ↓
View
  ↓
User


 */