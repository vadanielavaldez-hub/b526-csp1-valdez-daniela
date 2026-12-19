package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.Album;
import com.joysistvi.recordingapp.service.AlbumService;
import java.util.List;
import java.util.Scanner;

public class AlbumView {

    private final AlbumService albumService;
    private final Scanner scanner;

    public AlbumView(AlbumService albumService, Scanner scanner) {
        this.albumService = albumService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== Album Menu ===");
            System.out.println("1. View Active Albums");
            System.out.println("2. View Archived Albums");
            System.out.println("3. Add Album");
            System.out.println("4. Update Album");
            System.out.println("5. Search Album by Name");
            System.out.println("6. Archive Album");
            System.out.println("7. Restore Album");
            System.out.println("8. Delete Album Permanently");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            String input = scanner.nextLine().trim();
            switch (input) {
                case "1" -> printAlbums(albumService.getAllActiveAlbums());
                case "2" -> printAlbums(albumService.getAllArchivedAlbums());
                case "3" -> addAlbum();
                case "4" -> updateAlbum();
                case "5" -> searchAlbum();
                case "6" -> archiveAlbum();
                case "7" -> restoreAlbum();
                case "8" -> deleteAlbum();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addAlbum() {
        System.out.print("Album name: ");
        String name = scanner.nextLine();
        int year = readInt("Release year: ");
        int artistId = readInt("Artist ID: ");

        boolean saved = albumService.createAlbum(name, year, artistId);
        System.out.println(saved ? "Album added." : "Failed to add album.");
    }

    private void updateAlbum() {
        int id = readInt("Album ID to update: ");
        System.out.print("New album name: ");
        String name = scanner.nextLine();
        int year = readInt("New release year: ");
        int artistId = readInt("New artist ID: ");

        boolean updated = albumService.updateAlbum(id, name, year, artistId);
        System.out.println(updated ? "Album updated." : "Failed to update album.");
    }

    private void searchAlbum() {
        System.out.print("Keyword: ");
        String keyword = scanner.nextLine();
        printAlbums(albumService.searchAlbums(keyword));
    }

    private void archiveAlbum() {
        int id = readInt("Album ID to archive: ");
        boolean ok = albumService.archiveAlbum(id);
        System.out.println(ok ? "Album archived." : "Failed to archive album.");
    }

    private void restoreAlbum() {
        int id = readInt("Album ID to restore: ");
        boolean ok = albumService.restoreAlbum(id);
        System.out.println(ok ? "Album restored." : "Failed to restore album.");
    }

    private void deleteAlbum() {
        int id = readInt("Album ID to delete permanently: ");
        boolean ok = albumService.deleteAlbum(id);
        System.out.println(ok ? "Album deleted." : "Failed to delete album.");
    }

    private void printAlbums(List<Album> albums) {
        if (albums == null || albums.isEmpty()) {
            System.out.println("No albums found.");
            return;
        }
        for (Album album : albums) {
            String artistLabel = album.getArtistName() != null ? album.getArtistName() : "N/A";
            System.out.printf("ID: %d | Name: %s | Year: %d | Artist: %s (ID: %d) | Archived: %s%n",
                    album.getId(),
                    album.getName(),
                    album.getYear(),
                    artistLabel,
                    album.getArtistId(),
                    album.isArchived() ? "Yes" : "No");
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