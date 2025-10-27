package se.belinda.lunch.visalunch.restaurang.databas;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class RestaurangEntitet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String namn;
    private String url;
    private String containerSelector;
    private String tagTitel;
    private String tagBeskrivning;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNamn() {
        return namn;
    }

    public void setNamn(String namn) {
        this.namn = namn;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getContainerSelector() {
        return containerSelector;
    }

    public void setContainerSelector(String containerSelector) {
        this.containerSelector = containerSelector;
    }

    public String getTagTitel() {
        return tagTitel;
    }

    public void setTagTitel(String tagTitel) {
        this.tagTitel = tagTitel;
    }

    public String getTagBeskrivning() {
        return tagBeskrivning;
    }

    public void setTagBeskrivning(String tagBeskrivning) {
        this.tagBeskrivning = tagBeskrivning;
    }
}
