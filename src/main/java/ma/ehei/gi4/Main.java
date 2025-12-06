package ma.ehei.gi4;

import com.fasterxml.jackson.core.JsonProcessingException;

public class Main {
   public static void main(String[] args) throws JsonProcessingException {
	Etudiant etu=new Etudiant("nhari","chaimae");
	EtudiantMapper etuM=new EtudiantMapper();
	
	 String maper=etuM.mapper(etu);
	 System.out.println(maper);
	 
	}

}
