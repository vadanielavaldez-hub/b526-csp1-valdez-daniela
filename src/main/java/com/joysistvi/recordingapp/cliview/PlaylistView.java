package com.joysistvi.recordingapp.cliview;

import com.joysistvi.recordingapp.model.Playlist;
import com.joysistvi.recordingapp.service.PlaylistService;

import java.util.List;
import java.util.Scanner;

public class PlaylistView {
    private final PlaylistService playlistService;
    private final Scanner scanner;

    public PlaylistView(PlaylistService playlistService, Scanner scanner) {
        this.playlistService = playlistService;
        this.scanner = scanner;
    }

    public void handleMenu() {
        while (true) {
            System.out.println("\n=== Playlist Management ===");
            System.out.println("1. View active playlists");
            System.out.println("2. Create a playlist");
            System.out.println("3. Update a playlist");
            System.out.println("4. Search playlists");
            System.out.println("5. Archive a playlist");
            System.out.println("6. Restore a playlist");
            System.out.println("7. Permanently delete a playlist");
            System.out.println("0. Go back to the dashboard");

            int choice = promptForInt("Choice: ");
            switch (choice) {
                case 1 -> viewActivePlaylists();
                case 2 -> createPlaylist();
                case 3 -> updatePlaylist();
                case 4 -> searchPlaylists();
                case 5 -> archivePlaylist();
                case 6 -> restorePlaylist();
                case 7 -> deletePlaylist();
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void viewActivePlaylists() {
        List<Playlist> playlists = playlistService.getAllActivePlaylists();
        printPlaylists("Active Playlists", playlists);
    }

    private void createPlaylist() {
        System.out.print("Playlist name: ");
        String name = scanner.nextLine();
        int userId = promptForInt("Owner User ID: ");

        if (playlistService.createPlaylist(name, userId)) {
            System.out.println("Playlist created.");
        } else {
            System.out.println("Failed to create playlist. Check the name and owner User ID.");
        }
    }

    private void updatePlaylist() {
        int id = promptForInt("Playlist ID to update: ");
        System.out.print("New playlist name: ");
        String name = scanner.nextLine();
        int userId = promptForInt("New owner User ID: ");

        if (playlistService.updatePlaylist(id, name, userId)) {
            System.out.println("Playlist updated.");
        } else {
            System.out.println("Failed to update playlist. Check ID, name, and owner User ID.");
        }
    }

    private void searchPlaylists() {
        System.out.print("Search keyword: ");
        String keyword = scanner.nextLine();
        if (keyword == null || keyword.isBlank()) {
            System.out.println("Search keyword cannot be blank.");
            return;
        }
        List<Playlist> matches = playlistService.searchPlaylists(keyword);
        printPlaylists("Search Results", matches);
    }

    private void archivePlaylist() {
        List<Playlist> active = playlistService.getAllActivePlaylists();
        if (active.isEmpty()) {
            System.out.println("No active playlists to archive.");
            return;
        }
        printPlaylists("Active Playlists", active);
        int id = promptForInt("Playlist ID to archive: ");

        if (playlistService.archivePlaylist(id)) {
            System.out.println("Playlist archived.");
        } else {
            System.out.println("Failed to archive playlist.");
        }
    }

    private void restorePlaylist() {
        List<Playlist> archived = playlistService.getAllArchivedPlaylists();
        if (archived.isEmpty()) {
            System.out.println("No archived playlists to restore.");
            return;
        }
        printPlaylists("Archived Playlists", archived);
        int id = promptForInt("Playlist ID to restore: ");

        if (playlistService.restorePlaylist(id)) {
            System.out.println("Playlist restored.");
        } else {
            System.out.println("Failed to restore playlist.");
        }
    }

    private void deletePlaylist() {
        int id = promptForInt("Playlist ID to permanently delete: ");
        if (playlistService.deletePlaylist(id)) {
            System.out.println("Playlist permanently deleted.");
        } else {
            System.out.println("Failed to delete playlist.");
        }
    }

    private void printPlaylists(String title, List<Playlist> playlists) {
        System.out.println("\n--- " + title + " ---");
        if (playlists.isEmpty()) {
            System.out.println("No playlists found.");
            return;
        }
        for (Playlist p : playlists) {
            String owner = (p.getUsername() != null && !p.getUsername().isBlank())
                    ? p.getUsername() + " (#" + p.getUserId() + ")"
                    : "User #" + p.getUserId();
            System.out.printf("ID: %d | Name: %s | Owner: %s | Archived: %s%n",
                    p.getId(), p.getName(), owner, p.isArchived() ? "Yes" : "No");
        }
    }

    private int promptForInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}