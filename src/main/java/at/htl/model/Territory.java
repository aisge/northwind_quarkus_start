package at.htl.model;

import jakarta.persistence.*;

@Entity
@Table(name = "TERRITORIES")
public class Territory {

    @Id
    private String territoryid;
    private String territorydescription;

    @ManyToOne(optional = false)
    @JoinColumn(name = "REGIONID")
    private Region regionByRegionid;

    public String getTerritoryid() {
        return territoryid;
    }

    public void setTerritoryid(String territoryid) {
        this.territoryid = territoryid;
    }

    public String getTerritorydescription() {
        return territorydescription;
    }

    public void setTerritorydescription(String territorydescription) {
        this.territorydescription = territorydescription;
    }

    public Region getRegionByRegionid() {
        return regionByRegionid;
    }

    public void setRegionByRegionid(Region regionByRegionid) {
        this.regionByRegionid = regionByRegionid;
    }
}
