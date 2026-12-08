package cp.accont_tools.utils;




public class CheckSourceFile {

    public int check(String path) {

        int type = 99;
        
        if(path.contains("Номенклатуры")) {
        	type=0;
        }else if(path.contains("номенклатурам")) {
         	type=1;
        }
        return type;
    }
    

}
