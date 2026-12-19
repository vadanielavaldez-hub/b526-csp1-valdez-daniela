package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.repository.AlbumRepository;
import com.joysistvi.recordingapp.repository.SongRepository;
import java.util.Collections;
import java.util.List;

public class SongServiceImpl implements SongService {

    private final SongRepository songRepository;
    private final AlbumRepository albumRepository;

    public SongServiceImpl(SongRepository songRepository, AlbumRepository albumRepository) {
        this.songRepository = songRepository;
        this.albumRepository = albumRepository;
    }

    @Override
    public List<Song> getAllActiveSongs() {
        return songRepository.findAllActive();
    }

    @Override
    public List<Song> getAllArchivedSongs() {
        return songRepository.findAllArchived();
    }

    @Override
    public Song getSongById(int id) {
        if (id <= 0) {
            System.out.println("Song ID must be positive.");
            return null;
        }
        return songRepository.findById(id);
    }

    @Override
    public boolean createSong(String title, String genre, String length, int albumId) {
        if (!validateSongInput(title, genre, length, albumId)) {
            return false;
        }
        if (albumRepository.findById(albumId) == null) {
            System.out.println("Album ID " + albumId + " does not exist.");
            return false;
        }
        Song song = new Song(title.trim(), genre.trim(), length.trim(), albumId);
        return songRepository.save(song);
    }

    @Override
    public boolean updateSong(int id, String title, String genre, String length, int albumId) {
        if (id <= 0) {
            System.out.println("Song ID must be positive.");
            return false;
        }
        if (!validateSongInput(title, genre, length, albumId)) {
            return false;
        }
        if (albumRepository.findById(albumId) == null) {
            System.out.println("Album ID " + albumId + " does not exist.");
            return false;
        }
        Song existing = songRepository.findById(id);
        boolean archived = existing != null && existing.isArchived();
        Song song = new Song(id, title.trim(), genre.trim(), length.trim(), albumId, null, archived);
        return songRepository.update(song);
    }

    @Override
    public boolean deleteSong(int id) {
        if (id <= 0) {
            System.out.println("Song ID must be positive.");
            return false;
        }
        return songRepository.deleteById(id);
    }

    @Override
    public boolean archiveSong(int id) {
        if (id <= 0) {
            System.out.println("Song ID must be positive.");
            return false;
        }
        return songRepository.archiveById(id);
    }

    @Override
    public boolean restoreSong(int id) {
        if (id <= 0) {
            System.out.println("Song ID must be positive.");
            return false;
        }
        return songRepository.restoreById(id);
    }

    @Override
    public List<Song> searchSongs(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            System.out.println("Search keyword cannot be blank.");
            return Collections.emptyList();
        }
        return songRepository.searchByTitle(keyword.trim());
    }

    private boolean validateSongInput(String title, String genre, String length, int albumId) {
        if (title == null || title.isBlank()) {
            System.out.println("Song title cannot be blank.");
            return false;
        }
        if (genre == null || genre.isBlank()) {
            System.out.println("Genre cannot be blank.");
            return false;
        }
        if (length == null || length.isBlank()) {
            System.out.println("Length cannot be blank.");
            return false;
        }
        if (albumId <= 0) {
            System.out.println("Album ID must be positive.");
            return false;
        }
        return true;
    }
}