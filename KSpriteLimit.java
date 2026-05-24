import java.awt.*;

/**
 * 時間.
 */
public class KSpriteLimit extends KSprite implements KConstant {

	/**
	 * 表示する幅.
	 */
	private		int		WIDTH			= 32 * BLOCK_COL_COUNT;

	/**
	 * 表示中の時間.
	 */
	private		int		time			= 0;

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 */
	public KSpriteLimit(KPanel panel){

		super(panel);

		// 初期値
		intX = 32;
		intY = 46;

	} // end KSpriteLimit

	/**
	 * 時間設定.
	 * <pre>
	 * 時間を設定してください。
	 * </pre>
	 * @param time 時間
	 */
	public void setLimit(int time){

		// 保持
		this.time = time;

	}

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * </pre>
	 */
	public void run(){

		// 何もしない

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

		// 表示幅を計算
		int widthShow = (int)(this.WIDTH * ((float)time / LIMIT_INIT));

		g.drawImage(super.getImage(), intX, intY, 32 + widthShow, intY + getHeight(),
						0, 0, widthShow, getHeight(), panel);

	} // end paint

}
