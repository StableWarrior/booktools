package cp.accont_tools.entity;


 
import java.io.Serializable;

/**
 *
 * @author Дильбази Урфан
 */
public class OutDoc implements Serializable{
    
    /**
	 * 
	 */
	private static final long serialVersionUID = 9191327976357517948L;
	
	
	private String col_a; // date
    private Double col_b; // КОЛ-ВО, Карта (портал) Сбербанк Мерчант №501000083704 +
    private Double col_c; // СУММА, Карта (портал) Сбербанк Мерчант №501000083704 +
    private Double col_d; // КОЛ-ВО, Карта (ВТБ) Физические лица карты +
    private Double col_e; // Сумма, Карта (ВТБ) Физические лица карты +
    private Double col_f; // ВСЕГО Выручка Карты учащегося --
    private Double col_g; // КОЛ-ВО, Возврат Карта (ВТБ) Физические лица карты +
    private Double col_h; // СУММА, Возврат Карта (ВТБ) Физические лица карты +
    private Double col_i; // КОЛ-ВО, Браслеты (портал) Сбербанк Мерчант № -
    private Double col_j; // СУММА, Браслеты (портал) Сбербанк Мерчант № -
    private Double col_k; // КОЛ-ВО, Браслеты (ВТБ) Физические лица браслеты +
    private Double col_l; // СУММА, Браслеты (ВТБ) Физические лица браслеты +
    private Double col_m; // ВСЕГО Выручка Браслеты учащегося --
    private Double col_n; // КОЛ-ВО, Парковка всего --
    private Double col_o; // СУММА, Парковки ВТБ (Паркомат ПЗТ) Наличные +
    private Double col_p; // СУММА, Парковки ВТБ (Паркомат ПЗТ) Безнал (карта приложить) +
    private Double col_q; // ИТОГО, Парковки ВТБ (Паркомат ПЗТ) Безнал (карта приложить) + Наличные --
    private Double col_r; // СУММА, Парковки Сбербанк Мерчант №501000074857 +
    private Double col_s; // СУММА, Парковки РПР Сбербанк Мерчант №501000074857 +
    private Double col_t; // ИТОГО, Парковки Сбербанк Мерчант №501000074857 --
    private Double col_u; // СУММА, Парковки РПР ВТБ Физические лица РПР +
    private Double col_v; // СУММА, Парковки МобиДеньги +
    private Double col_w; // ВСЕГО Выручка Парковки
    private Double col_x; // КОЛ-ВО, Возврат Парковки ВТБ Физические лица
    private Double col_y; // СУММА, Возврат Парковки ВТБ Физические лица
    private Double col_z; // Итого выручка за день
    private Double col_aa; // КОЛ-ВО, Подписка
    private Double col_ab; // СУММА, Выручка подписки
    private Double col_ac; // КОЛ-ВО, Возврат подписки
    private Double col_ad; // СУММА, Возврат подписки
    private Double col_ae; // КОЛ-ВО, Возврат Парковки ПЗТ Светланская
    private Double col_af; // СУММА, Возврат Парковки ПЗТ Светланская
    private Double col_ag; // КОЛ-ВО, Возврат Парковки ПЗТ Уткинская
    private Double col_ah; // СУММА, Возврат Парковки ПЗТ Уткинская
    private Double col_ai; // КОЛ-ВО, Возврат Парковки Сбербанк ЕП
    private Double col_aj; // СУММА, Возврат Парковки Сбербанк ЕП

    public String getCol_a() {
        return col_a;
    }

    public void setCol_a(String col_a) {
        this.col_a = col_a;
    }

    public Double getCol_b() {
        return col_b;
    }

    public void setCol_b(Double col_b) {
        this.col_b = col_b;
    }

    public Double getCol_c() {
        return col_c;
    }

    public void setCol_c(Double col_c) {
        this.col_c = col_c;
    }

    public Double getCol_d() {
        return col_d;
    }

    public void setCol_d(Double col_d) {
        this.col_d = col_d;
    }

    public Double getCol_e() {
        return col_e;
    }

    public void setCol_e(Double col_e) {
        this.col_e = col_e;
    }

    public Double getCol_f() {
        return col_f;
    }

    public void setCol_f(Double col_f) {
        this.col_f = col_f;
    }

    public Double getCol_g() {
        return col_g;
    }

    public void setCol_g(Double col_g) {
        this.col_g = col_g;
    }

    public Double getCol_h() {
        return col_h;
    }

    public void setCol_h(Double col_h) {
        this.col_h = col_h;
    }

    public Double getCol_i() {
        return col_i;
    }

    public void setCol_i(Double col_i) {
        this.col_i = col_i;
    }

    public Double getCol_j() {
        return col_j;
    }

    public void setCol_j(Double col_j) {
        this.col_j = col_j;
    }

    public Double getCol_k() {
        return col_k;
    }

    public void setCol_k(Double col_k) {
        this.col_k = col_k;
    }

    public Double getCol_l() {
        return col_l;
    }

    public void setCol_l(Double col_l) {
        this.col_l = col_l;
    }

    public Double getCol_m() {
        return col_m;
    }

    public void setCol_m(Double col_m) {
        this.col_m = col_m;
    }

    public Double getCol_n() {
        return col_n;
    }

    public void setCol_n(Double col_n) {
        this.col_n = col_n;
    }

    public Double getCol_o() {
        return col_o;
    }

    public void setCol_o(Double col_o) {
        this.col_o = col_o;
    }

    public Double getCol_p() {
        return col_p;
    }

    public void setCol_p(Double col_p) {
        this.col_p = col_p;
    }

    public Double getCol_q() {
        return col_q;
    }

    public void setCol_q(Double col_q) {
        this.col_q = col_q;
    }

    public Double getCol_r() {
        return col_r;
    }

    public void setCol_r(Double col_r) {
        this.col_r = col_r;
    }

    public Double getCol_s() {
        return col_s;
    }

    public void setCol_s(Double col_s) {
        this.col_s = col_s;
    }

    public Double getCol_t() {
        return col_t;
    }

    public void setCol_t(Double col_t) {
        this.col_t = col_t;
    }

    public Double getCol_u() {
        return col_u;
    }

    public void setCol_u(Double col_u) {
        this.col_u = col_u;
    }

    public Double getCol_v() {
        return col_v;
    }

    public void setCol_v(Double col_v) {
        this.col_v = col_v;
    }

    public Double getCol_w() {
        return col_w;
    }

    public void setCol_w(Double col_w) {
        this.col_w = col_w;
    }

    public Double getCol_x() {
        return col_x;
    }

    public void setCol_x(Double col_x) {
        this.col_x = col_x;
    }

    public Double getCol_y() {
        return col_y;
    }

    public void setCol_y(Double col_y) {
        this.col_y = col_y;
    }

    public Double getCol_z() {
        return col_z;
    }

    public void setCol_z(Double col_z) {
        this.col_z = col_z;
    }

    public Double getCol_aa() {
        return col_aa;
    }

    public void setCol_aa(Double col_aa) {
        this.col_aa = col_aa;
    }

    public Double getCol_ab() {
        return col_ab;
    }

    public void setCol_ab(Double col_ab) {
        this.col_ab = col_ab;
    }

    public Double getCol_ac() {
        return col_ac;
    }

    public void setCol_ac(Double col_ac) {
        this.col_ac = col_ac;
    }

    public Double getCol_ad() {
        return col_ad;
    }

    public void setCol_ad(Double col_ad) {
        this.col_ad = col_ad;
    }

    public Double getCol_ae() { return col_ae; }
    public void setCol_ae(Double col_ae) { this.col_ae = col_ae; }
    public Double getCol_af() { return col_af; }
    public void setCol_af(Double col_af) { this.col_af = col_af; }
    public Double getCol_ag() { return col_ag; }
    public void setCol_ag(Double col_ag) { this.col_ag = col_ag; }
    public Double getCol_ah() { return col_ah; }
    public void setCol_ah(Double col_ah) { this.col_ah = col_ah; }
    public Double getCol_ai() { return col_ai; }
    public void setCol_ai(Double col_ai) { this.col_ai = col_ai; }
    public Double getCol_aj() { return col_aj; }
    public void setCol_aj(Double col_aj) { this.col_aj = col_aj; }
    
}
