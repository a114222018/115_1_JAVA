// 類別：SampleOverloadDemo（過載比較入口）
// 意義：把同一台車經不同型態的參考、以及樣本盒與手動數量，並排交給 print 的程式入口。
// 作用：用六行輸出比較編譯器各選到哪一個 print。
public class SampleOverloadDemo {
    public static void main(String[] args) {
        Rover rover = new HeavyRover(20, 0);
        Mission mission = new Mission(rover);
        mission.run(new int[] {1, 1, 2});

        SampleSource source = rover;
        SampleTray tray = new SampleTray(4);
        SampleTray empty = new SampleTray(0);

        SampleReport.print("重型車(Rover)", rover);
        SampleReport.print("重型車(SampleSource)", source);
        SampleReport.print("重型車(轉型)", (SampleSource) rover);
        SampleReport.print("樣本盒", tray);
        SampleReport.print("空盒", empty);
        SampleReport.print("手動數量", 7);
    }
}