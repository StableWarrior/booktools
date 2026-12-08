package cp.accont_tools.ofd;

import java.util.ArrayList;
import java.util.List;

import cp.accont_tools.entity.InputDoc;
import cp.accont_tools.utils.Logout;

public class DocSelector {

	public List<InputDoc> selectVariant(String path, int var) {
		
		//CheckSourceFile source = new CheckSourceFile();
        OfdReader xread = new OfdReader();
        OfdReaderAstral astral = new OfdReaderAstral();

        List<InputDoc> list = new ArrayList<>();
		
		try {
			
			switch (var) {			
				
			case 0->{
				list = xread.convertxls(path);
			}
			
			case 1 ->{
				list = astral.getAstralList(path);
				//source.checkDublicate(list);
			}
			
			default->{
				throw new IllegalArgumentException("Unexpected value: " + var);
				}
			}
			
		}catch(Exception ex) {
			System.out.println(ex.getMessage());
			new Logout().outLog("DocSelector"+ex.getMessage());
		}
		
		return list;
		
	}
	
	

}
