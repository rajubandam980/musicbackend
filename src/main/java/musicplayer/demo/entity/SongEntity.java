package musicplayer.demo.entity;

import java.util.Arrays;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table(name="Songs")
public class SongEntity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String artist;
	private String contantType;
	
	@Lob
    @Column(columnDefinition = "LONGBLOB")
	private byte[] musicData;
	
	public SongEntity() {}

	@Override
	public String toString() {
		return "SongEntity [id=" + id + ", title=" + title + ", artist=" + artist + ", contantType=" + contantType
				+ ", musicData=" + Arrays.toString(musicData) + "]";
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getArtist() {
		return artist;
	}

	public void setArtist(String artist) {
		this.artist = artist;
	}

	public String getContantType() {
		return contantType;
	}

	public void setContantType(String contantType) {
		this.contantType = contantType;
	}

	public byte[] getMusicData() {
		return musicData;
	}

	public void setMusicData(byte[] musicData) {
		this.musicData = musicData;
	}	

}
