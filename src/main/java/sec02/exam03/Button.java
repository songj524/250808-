package sec02.exam03;

public class Button {

	OnClickListener listener;
	
	void setOnClickListener(OnClickListener listerner) {
		this.listener = listerner;
	}
	
	void touch() {
		listener.onClick();
	}
	
	static interface OnClickListener{
		void onClick();
	}
}
