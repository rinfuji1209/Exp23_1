
public class Task {
	String title;
	String dueDate;
	int priority;

	Task() {
		this.title = "未設定";
		this.title = "未設定";
		this.dueDate = "未定";
		this.priority = 0;
		System.out.println("新しいタスクを作成しました。");
		System.out.println("注意：フィールドは未設定の初期値です。必要に応じて更新してください。");
	}

	Task(String title, String dueDate, int priority) {
		this.title = title;
		this.dueDate = dueDate;
		this.priority = priority;
	}

	void showInfo() {
		System.out.println("『" + title + "』は 期限：" + dueDate+ "、優先度：" + priority);
	}
}