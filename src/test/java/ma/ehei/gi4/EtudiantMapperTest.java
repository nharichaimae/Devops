package ma.ehei.gi4;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.core.JsonProcessingException;

public class EtudiantMapperTest {
	
	@Test
	public void testmapper() throws JsonProcessingException {
		Etudiant etu=new Etudiant("nhari","chaimae");
		EtudiantMapper etuM=new EtudiantMapper();
		String map=etuM.mapper(etu);
		assertNotNull(map);
	
		
	}
	
	
	

}
