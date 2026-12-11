// 類別：SampleReport（樣本報表）
// 意義：地面站的報表工具，所有方法都叫 print，靠「參數不同」區分（過載）。
// 作用：呼叫時，編譯器依引數的個數與宣告型態，選出要用哪一個 print。
public class SampleReport {
    // print（共用報表）：印出一行「<標籤> 樣本數=<數量>」。任何實作 SampleSource 的物件都能傳入。
    public static void print(String label, SampleSource source) {
        print(label, source.getSamples());
    }

    // print（車輛詳報）：接收 Rover，印出樣本數與能源。
    public static void print(String label, Rover rover) {
        System.out.println(label + " 樣本數=" + rover.getSamples() + ", 能源=" + rover.getEnergy());
    }

    // print（手動數量）：接收 int，印出共用報表格式。
    public static void print(String label, int samples) {
        System.out.println(label + " 樣本數=" + samples);
    }
}