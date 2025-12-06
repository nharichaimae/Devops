package ma.ehei.gi4;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

public class EtudiantMapper {
	
	public String mapper(Etudiant ete) throws JsonProcessingException {
		
		XmlMapper xmlmapper=new XmlMapper();
		
		return  xmlmapper.writeValueAsString(ete);
		
	}

}
