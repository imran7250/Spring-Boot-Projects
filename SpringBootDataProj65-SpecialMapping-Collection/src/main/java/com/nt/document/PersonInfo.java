package com.nt.document;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection="Person_info")
public class PersonInfo {

    @Id
    private Integer pid; // Use String (Mongo will store ObjectId)
    
    private String pname;
    private String paddrs;
    private String[] favColors;
    private List<String> friends;
    private Set<Long> contactNumbers;
    private Map<String, Long> bankAccountDetails;
    private Properties idDetails; // changed from Properties
}
