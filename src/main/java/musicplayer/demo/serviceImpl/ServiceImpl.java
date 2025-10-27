package musicplayer.demo.serviceImpl;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import musicplayer.demo.entity.SongEntity;
import musicplayer.demo.repository.Songrepo;
import musicplayer.demo.service.SongService;

@Service
public class ServiceImpl implements SongService{
	
	@Autowired
	private Songrepo songrepo;

	@Override
	public SongEntity uploadSong(MultipartFile file, String title, String artist) throws Exception {
		
		String uploadDir = "uploads";
		Path uploadPath = Paths.get(uploadDir);
		
		if(!Files.exists(uploadPath)) {
			Files.createDirectories(uploadPath);
		}
	    Path filePath = uploadPath.resolve(file.getOriginalFilename());
	    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
	  
		
		SongEntity song = new SongEntity();
		song.setTitle(title);
		song.setArtist(artist);
		song.setContantType(file.getContentType());
		song.setMusicData(file.getBytes());
		
		return songrepo.save(song);
	}

	@Override
	public List<SongEntity> getAllSongs() {
		
		return songrepo.findAll();
	}

	@Override
	public SongEntity getSongById(Long id) {
		
		return songrepo.findById(id).orElseThrow(() -> new RuntimeException("Song not find with id "+id));
	}

}
