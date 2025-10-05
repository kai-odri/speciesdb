package speciesapp.model;

// class for species objects
public class Species {
    private int speciesId;
    private String commonName;
    private String scientificName;
    private String classification;
    private String habitat;
    private String status;

    public Species() {}

    // getters + setters for each field BOILERPLATE
    public int getSpeciesId() { return speciesId; }
    public void setSpeciesId(int speciesId) { this.speciesId = speciesId; }

    public String getCommonName() { return commonName; }
    public void setCommonName(String commonName) { this.commonName = commonName; }

    public String getScientificName() { return scientificName; }
    public void setScientificName(String scientificName) { this.scientificName = scientificName; }

    public String getClassification() { return classification; }
    public void setClassification(String classification) { this.classification = classification; }

    public String getHabitat() { return habitat; }
    public void setHabitat(String habitat) { this.habitat = habitat; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

