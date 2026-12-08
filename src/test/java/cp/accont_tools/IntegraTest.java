package cp.accont_tools;




import java.io.IOException;
import java.util.List;

import cp.accont_tools.entity.InputDoc;
import cp.accont_tools.ofd.OfdIntegra;

public class IntegraTest {

	public static void main(String[] args) throws IOException {
		
		OfdIntegra itg = new OfdIntegra();
		//itg.getReceiptList(itg.getToken());
		itg.getToken();
		List<InputDoc> receipts= itg.getReceipts("2025-05-02", "2025-05-03");
		System.out.println(receipts.size()+" receipts");
		
		receipts.forEach(r->{
			System.out.println(r.getMerchfull()+" "+r.getRevenue());
		});

	}

}
