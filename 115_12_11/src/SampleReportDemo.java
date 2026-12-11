// 類別：SampleReportDemo（舊報表入口）
// 意義：第 9 週留下的報表示範入口，規格是三行都印共用格式。
// 作用：觀察新增 Rover 過載後，透過向上轉型 (SampleSource) 維持原本的共用報表輸出。
public class SampleReportDemo {
    public static void main(String[] args) {
        Rover heavy = new HeavyRover(20, 0);
        Mission mission = new Mission(heavy);
        mission.run(new int[] {1, 1, 2});

        SampleTray tray = new SampleTray(4);
        SampleTray empty = new SampleTray(0);

        SampleReport.print("重型探測車", (SampleSource) heavy);
        SampleReport.print("樣本盒", tray);
        SampleReport.print("空盒", empty);
    }
}