import java.awt.*;

/**
 * 時間ブロック.
 */
public class KSpriteBlockLimit extends KSprite implements KConstant {

	/**
	 * 時間（位置）.
	 */
	private		int			time				= 0;

	/**
	 * 急ぐフラグ.
	 */
	private		boolean		flgHurryup			= false;

	/**
	 * 時間停止フラグ.
	 */
	private		boolean		flgStop				= false;

	/**
	 * 前景色.
	 */
	private		Color		colorForeground		= Color.white;

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 */
	public KSpriteBlockLimit(KPanel panel){

		super(panel);

	} // end KSpriteBlockLimit

	/**
	 * 急ぐフラグ設定.
	 * @param flgHurryup true：急げ！ ／ false：通常
	 */
	public void setHurryup(boolean flgHurryup){
		this.flgHurryup = flgHurryup;
	}

	/**
	 * 時間開始.
	 */
	public void start(){
		this.flgStop = false;
	}

	/**
	 * 時間停止.
	 */
	public void stop(){
		this.flgStop = true;
	}

	/**
	 * 前景色設定.
	 * @param color 前景色
	 */
	public void setForeground(Color color){
		// 文字列設定
		this.colorForeground = color;
	}

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * </pre>
	 */
	public void run(){

		// 時間停止していない場合、
		if(!flgStop){

			// 時間の計算
			time = time + ((flgHurryup)?6: 1);
			time = (time > 360 * 5)?time - 360 * 5: time;

		} // end if 時間停止していない場合

	} // end run

	/**
	 * スプライト描画.
	 * <pre>
	 * 表示の必要があれば実行されます。
	 * パネルクラスから呼び出されます。
	 * </pre>
	 * @param g グラフィックオブジェクト
	 */
	public void paint(Graphics g){

		// スーパークラスを呼び出す
		super.paint(g);

		// 白に設定
		g.setColor(this.colorForeground);

		// ラジアン計算
		double rad0 = Math.toRadians((double)(time % 360));

		// X位置計算
		int intXHand0 = (int)(Math.cos(rad0) * 14) + 16;
		// Y位置計算
		int intYHand0 = (int)(Math.sin(rad0) * 14) + 16;

		// 線を引く
		g.drawLine(getX() + 16, getY() + 16, getX() + intXHand0, getY() + intYHand0);

		// ラジアン計算
		double rad1 = Math.toRadians((double)(time / 5));

		// X位置計算
		int intXHand1 = (int)(Math.cos(rad1) * 10) + 16;
		// Y位置計算
		int intYHand1 = (int)(Math.sin(rad1) * 10) + 16;

		// 線を引く
		g.drawLine(getX() + 16, getY() + 16, getX() + intXHand1, getY() + intYHand1);

	} // end paint

}
