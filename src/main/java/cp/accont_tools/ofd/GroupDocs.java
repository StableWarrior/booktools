package cp.accont_tools.ofd;


import java.util.ArrayList;
import java.util.Comparator;
//import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import cp.accont_tools.entity.InputDoc;
import cp.accont_tools.entity.OutDoc;


/**
 *
 * @author Дильбази Урфан
 */
public class GroupDocs {

    public List<OutDoc> groupIndoc(List<InputDoc> list /*, String dir */) {
        

        List<OutDoc> outList = new ArrayList<>();
        
        List<String> nohandled = new ArrayList<>();

        Map<String, List<InputDoc>> byLastDate = list.stream().collect(Collectors.groupingBy(InputDoc::getStrDate));

        System.out.println("group " + byLastDate.size());

        for (Map.Entry<String, List<InputDoc>> entry : byLastDate.entrySet()) {

            //Date col_a = null;
            Double col_b = 0.0, col_c = 0.0, col_d = 0.0, col_e = 0.0, col_f = 0.0, col_g = 0.0, col_h = 0.0, col_i = 0.0, col_j = 0.0, col_k = 0.0,
                    col_l = 0.0, col_m = 0.0, col_n = 0.0, col_o = 0.0, col_p = 0.0, col_q = 0.0, col_r = 0.0, col_s = 0.0, col_t = 0.0, col_u = 0.0, 
                    col_v = 0.0, col_w = 0.0, col_x = 0.0, col_y = 0.0, col_z = 0.0, col_ae = 0.0, col_af = 0.0, col_ag = 0.0, col_ah = 0.0, col_ai = 0.0, col_aj = 0.0, /*quant_pn=0.0,*/ quant_po=0.0, quant_ps = 0.0, quant_pr=0.0, quant_pu=0.0, quant_pv=0.0,
                    col_aa = 0.0, col_ab = 0.0, col_ac = 0.0, col_ad = 0.0;

            //System.out.println("key " + entry.getKey() + " value " + entry.getValue().size());

            List<InputDoc> il = entry.getValue();

            for (InputDoc l : il) {
                System.out.println("DEBUG2: merchand=" + l.getMerchand() + " merchfull=" + l.getMerchfull());
                
                if(l.getMerchand().equals("оплата за карту")){
                    //Карта (портал) Сбербанк Мерчант №501000083704 
                    col_b=col_b+l.getQuantity();
                    col_c=col_c+l.getBank();
                }else if(l.getMerchand().equals("карта учащегося")){
                    //Карта (ВТБ) Физические лица карты
                    col_e=col_e+l.getBank();
                    col_d=col_d+l.getQuantity();
                }else if(l.getMerchand().equals("карта возврат") || l.getMerchand().equals("возврат оплаты за карту учащегося")){
                    //Возврат Карта (ВТБ) Физические лица карты
                    col_g = col_g+l.getReturnquant();
                    col_h = col_h+l.getReturnsum();
                }else if(l.getMerchand().equals("браслет учащегося")){
                    //Браслеты (ВТБ) Физические лица браслеты
                    col_k=col_k+l.getQuantity();
                    col_l=col_l+l.getBank();
                }else if(l.getMerchand().contains("оплата парковки") || l.getMerchand().contains("оплата за парковку")){
                    //Парковки
                    String mf = (l.getMerchfull() != null) ? l.getMerchfull().toLowerCase() : "";
                    if(mf.contains("по грз") || mf.contains("по талону") || mf.contains("по утерянному талону")){
                        //Парковки ВТБ (Паркомат ПЗТ)
                        if(mf.contains("ул. уткинская")){
                            col_p = col_p+l.getRevenue();
                        }else if(mf.contains("ул. светланская")){
                            col_o = col_o+l.getRevenue();
                        }
                        quant_po=quant_po+l.getQuantity();
                    }else{
                        //Парковки Сбербанк ЕП
                        col_r = col_r+l.getRevenue();
                        quant_pr=quant_pr+l.getQuantity();
                    }
                }else if(l.getMerchand().equals("покупка резидентного")){
                    //Парковки РПР ВТБ Физические лица РПР
                    quant_pu = quant_pu+l.getQuantity();
                     col_u =col_u+l.getBank();
                }else if(l.getMerchand().equals("пользование парковочным")){
                    //Парковки МобиДеньги
                    quant_pv = quant_pv+l.getQuantity();
                    col_v = col_v+l.getBank()+l.getCash();
                    if(l.getBank()+l.getCash()!=l.getRevenue()){
                        nohandled.add("Строка №"+l.getRowNum()+" Ошибка: Выручка <> банк + касса "+l.getMerchand());
                    }
                }else if(l.getMerchand().equals("возврат подписки") || l.getMerchfull().toLowerCase().contains("возврат оплаты за подписку скд")){
                    //Возврат подписки
                    col_ac=col_ac+l.getReturnquant();
                    col_ad=col_ad+l.getReturnsum();
                }else if("возврат оплаты".equals(l.getMerchand())){
                    //Возвраты
                    String mf = (l.getMerchfull() != null) ? l.getMerchfull().toLowerCase() : "";
                    if(mf.contains("парковк")){
                        if(mf.contains("оплаты за парковку") || mf.contains("оплата за парковку")){
                            //Возврат Парковки Сбербанк ЕП
                            col_ai=col_ai+l.getReturnquant();
                            col_aj=col_aj+l.getReturnsum();
                        }else if(mf.contains("оплаты парковки") || mf.contains("оплата парковки")){
                            //Возврат ПЗТ Светланская / Уткинская
                            if(mf.contains("ул. светланская")){
                                col_ae=col_ae+l.getReturnquant();
                                col_af=col_af+l.getReturnsum();
                            }else if(mf.contains("ул. уткинская")){
                                col_ag=col_ag+l.getReturnquant();
                                col_ah=col_ah+l.getReturnsum();
                            }
                        }
                    }
                }else if(l.getMerchand().equals("парковка возврат")){
                    //Возврат Парковки ВТБ Физические лица
                    col_x=col_x+l.getReturnquant();
                    col_y=col_y+l.getReturnsum();
                }else if(l.getMerchand().equals("оказание услуг") || l.getMerchand().equals("оплата парковочного")){
                    //Парковки РПР Сбербанк Мерчант №501000074857
                    col_s=col_s+l.getBank();
                    quant_ps = quant_ps+l.getQuantity();
                }else if(l.getMerchand().equals("подписка") || l.getMerchand().equals("оплата за подписку")){
                    //Подписка
                    col_aa=col_aa+l.getQuantity();
                    col_ab=col_ab+l.getBank();
                }else{
                    nohandled.add("Строка №"+l.getRowNum()+" "+l.getMerchand());
                    //System.out.println("Строка №"+l.getRowNum()+" "+l.getMerchand());
                }
         
            }
            
            OutDoc out = new OutDoc();
            
            out.setCol_a(entry.getKey());
            out.setCol_b(col_b);
            out.setCol_c(col_c);
            out.setCol_d(col_d);
            out.setCol_e(col_e);
            
            col_f=col_c+col_e;
            out.setCol_f(col_f);
            
            out.setCol_g(col_g);
            out.setCol_h(col_h);
            
            out.setCol_i(col_i);
            out.setCol_j(col_j);
            out.setCol_k(col_k);
            out.setCol_l(col_l);
            
            col_m=col_j+col_l;
            out.setCol_m(col_m);
            
            col_n= quant_po+quant_pr+quant_pu+quant_pv+quant_ps;
            out.setCol_n(col_n);

            out.setCol_o(col_o);          
            out.setCol_p(col_p);
            
            col_q = col_o+col_p;
            out.setCol_q(col_q);
            
            out.setCol_r(col_r);            
            out.setCol_s(col_s);

            col_t=col_r+col_s;
            out.setCol_t(col_t);
            
            out.setCol_u(col_u);
            out.setCol_v(col_v);
            
            col_w=col_q+col_t+col_u+col_v;
            out.setCol_w(col_w);
                        
            out.setCol_x(col_x);
            out.setCol_y(col_y);
            
            out.setCol_aa(col_aa);
            out.setCol_ab(col_ab);
            out.setCol_ac(col_ac);
            out.setCol_ad(col_ad);
            out.setCol_ae(col_ae);
            out.setCol_af(col_af);
            out.setCol_ag(col_ag);
            out.setCol_ah(col_ah);
            out.setCol_ai(col_ai);
            out.setCol_aj(col_aj);
            
            col_z=col_f+col_m+col_w+col_ab-col_ad-col_af-col_ah-col_aj-col_y-col_h;
            out.setCol_z(col_z);    
            
            outList.add(out);
        }
        nohandled.add("---------");
        //nohandled.add(new Date().toString()+" -> необработанных строк: "+(nohandled.size()-1));
        //new Logout().outList(nohandled, dir+"/необработанные.txt");
        
        
        Comparator<OutDoc> compare = Comparator.comparing(OutDoc :: getCol_a);
        List<OutDoc> sorted = outList.stream().sorted(compare).collect(Collectors.toList());
        //System.out.println("out list "+outList.size());
        //sorted.forEach(o->{System.out.println("date out "+o.getCol_a());});
        return sorted;

    }

}

