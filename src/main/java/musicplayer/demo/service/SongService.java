package musicplayer.demo.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import musicplayer.demo.entity.SongEntity;

public interface SongService {
	
	SongEntity uploadSong(MultipartFile file, String title, String artist) throws Exception;
	List<SongEntity> getAllSongs();
	SongEntity getSongById(Long id);

}
