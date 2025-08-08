package sec01.exam06;

public class Button {

	OnClickListener listener;
	
	void setOnClickListener(OnClickListener listerner) {
		this.listener = listerner;
	}
	
	void touch() {
		listener.onClick();
	}
	
	public static interface OnClickListener{
		void onClick();
	}
}
