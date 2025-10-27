package musicplayer.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import musicplayer.demo.entity.SongEntity;

public interface Songrepo extends JpaRepository<SongEntity, Long>{
	
	

}