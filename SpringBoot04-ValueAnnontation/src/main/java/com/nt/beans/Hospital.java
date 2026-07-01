package com.nt.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("hsptl")
@Data
public class Hospital {

    @Value("KIMS")
    private String name;   

    @Value("30")
    private int rank;
      
    @Value("${hsptl.name}")
    private String name1;

    @Value("${hsptl.age}")   
    private int age;

    @Value("${path}")
    private String PathData;

    @Value("${os.name}")
    private String os;
    
    //@Autowired
    @Value("#{linfo}")
    private LabTestsInfo info;
    
    
    @Value("#{linfo.bloodProfilePrice+linfo.rtpcrPrice+linfo.echo2DPrice}")  
    private float LabTestsBillAmmount;      
    

    // ✅ Getter
    public float getLabTestsBillAmmount() {
        return LabTestsBillAmmount;
    }

    // ✅ Setter
    public void setLabTestsBillAmmount(float labTestsBillAmmount) {
        this.LabTestsBillAmmount = labTestsBillAmmount;
    }

 
                        

    // Getters and Setters
    public String getName() {
        return name;
    }    

    public void setName(String name) {
        this.name = name;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public String getName1() {
        return name1;
    }

    public void setName1(String name1) {
        this.name1 = name1;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPathData() {
        return PathData;
    }

    public void setPathData(String pathData) {
        this.PathData = pathData;
    }

    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    @Override
    public String toString() {
        return "Hospital [name=" + name + ", rank=" + rank + ", name1=" + name1 + ", age=" + age + ", PathData="
                + PathData + ", os=" + os + ", LabTestsBillAmmount="+LabTestsBillAmmount+"]";
    }
        
	public LabTestsInfo getInfo() {
		return info;
	}

	public void setInfo(LabTestsInfo info) {
		this.info = info;
	}
}
