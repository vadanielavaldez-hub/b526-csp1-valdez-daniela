package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.service.SongService;
import java.util.List;
import java.util.Scanner;

public class SongView {

    private final SongService songService;
    private final Scanner scanner;

    public SongView(SongService songService, Scanner scanner) {
        this.songService = songService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== Song Menu ===");
            System.out.println("1. View Active Songs");
            System.out.println("2. View Archived Songs");
            System.out.println("3. Add Song");
            System.out.println("4. Update Song");
            System.out.println("5. Search Song by Title");
            System.out.println("6. Archive Song");
            System.out.println("7. Restore Song");
            System.out.println("8. Delete Song Permanently");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1" -> displayAllSongs();
                case "2" -> displayArchivedSongs();
                case "3" -> promptCreateSong();
                case "4" -> promptUpdateSong();
                case "5" -> promptSearchSongs();
                case "6" -> promptArchiveSong();
                case "7" -> promptRestoreSong();
                case "8" -> promptDeleteSong();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    public void displayAllSongs() {
        printSongs(songService.getAllActiveSongs(), "No active songs found.");
    }

    public void displayArchivedSongs() {
        printSongs(songService.getAllArchivedSongs(), "No archived songs found.");
    }

    public void promptCreateSong() {
        System.out.print("Song title: ");
        String title = scanner.nextLine();
        System.out.print("Genre: ");
        String genre = scanner.nextLine();
        System.out.print("Length (e.g. 3:45): ");
        String length = scanner.nextLine();
        int albumId = readInt("Album ID: ");

        boolean saved = songService.createSong(title, genre, length, albumId);
        System.out.println(saved ? "Song added." : "Failed to add song.");
    }

    public void promptUpdateSong() {
        List<Song> active = songService.getAllActiveSongs();
        if (active == null || active.isEmpty()) {
            System.out.println("No active songs to update.");
            return;
        }
        printSongs(active, "No active songs found.");

        int id = readInt("Song ID to update: ");
        System.out.print("New song title: ");
        String title = scanner.nextLine();
        System.out.print("New genre: ");
        String genre = scanner.nextLine();
        System.out.print("New length (e.g. 3:45): ");
        String length = scanner.nextLine();
        int albumId = readInt("New album ID: ");

        boolean updated = songService.updateSong(id, title, genre, length, albumId);
        System.out.println(updated ? "Song updated." : "Failed to update song.");
    }

    public void promptDeleteSong() {
        List<Song> active = songService.getAllActiveSongs();
        if (active == null || active.isEmpty()) {
            System.out.println("No active songs to delete.");
            return;
        }
        printSongs(active, "No active songs found.");

        int id = readInt("Song ID to delete permanently: ");
        boolean ok = songService.deleteSong(id);
        System.out.println(ok ? "Song deleted." : "Failed to delete song.");
    }

    public void promptArchiveSong() {
        List<Song> active = songService.getAllActiveSongs();
        if (active == null || active.isEmpty()) {
            System.out.println("No active songs to archive.");
            return;
        }
        printSongs(active, "No active songs found.");

        int id = readInt("Song ID to archive: ");
        boolean ok = songService.archiveSong(id);
        System.out.println(ok ? "Song archived." : "Failed to archive song.");
    }

    public void promptRestoreSong() {
        List<Song> archived = songService.getAllArchivedSongs();
        if (archived == null || archived.isEmpty()) {
            System.out.println("No archived songs to restore.");
            return;
        }
        printSongs(archived, "No archived songs found.");

        int id = readInt("Song ID to restore: ");
        boolean ok = songService.restoreSong(id);
        System.out.println(ok ? "Song restored." : "Failed to restore song.");
    }

    public void promptSearchSongs() {
        System.out.print("Keyword: ");
        String keyword = scanner.nextLine();
        printSongs(songService.searchSongs(keyword), "No matching songs found.");
    }

    private void printSongs(List<Song> songs, String emptyMessage) {
        if (songs == null || songs.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (Song song : songs) {
            String albumLabel = song.getAlbumName() != null ? song.getAlbumName() : "N/A";
            System.out.printf("ID: %d | Title: %s | Genre: %s | Length: %s | Album: %s (ID: %d) | Archived: %s%n",
                    song.getId(),
                    song.getTitle(),
                    song.getGenre(),
                    song.getLength(),
                    albumLabel,
                    song.getAlbumId(),
                    song.isArchived() ? "Yes" : "No");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}