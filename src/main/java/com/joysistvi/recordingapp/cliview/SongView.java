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

    public void showMenu() {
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
                case "1" -> printSongs(songService.getAllActiveSongs());
                case "2" -> printSongs(songService.getAllArchivedSongs());
                case "3" -> addSong();
                case "4" -> updateSong();
                case "5" -> searchSong();
                case "6" -> archiveSong();
                case "7" -> restoreSong();
                case "8" -> deleteSong();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addSong() {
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

    private void updateSong() {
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

    private void searchSong() {
        System.out.print("Keyword: ");
        String keyword = scanner.nextLine();
        printSongs(songService.searchSongs(keyword));
    }

    private void archiveSong() {
        int id = readInt("Song ID to archive: ");
        boolean ok = songService.archiveSong(id);
        System.out.println(ok ? "Song archived." : "Failed to archive song.");
    }

    private void restoreSong() {
        int id = readInt("Song ID to restore: ");
        boolean ok = songService.restoreSong(id);
        System.out.println(ok ? "Song restored." : "Failed to restore song.");
    }

    private void deleteSong() {
        int id = readInt("Song ID to delete permanently: ");
        boolean ok = songService.deleteSong(id);
        System.out.println(ok ? "Song deleted." : "Failed to delete song.");
    }

    private void printSongs(List<Song> songs) {
        if (songs == null || songs.isEmpty()) {
            System.out.println("No songs found.");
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