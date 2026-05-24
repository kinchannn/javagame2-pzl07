import java.awt.*;

/**
 * 星.
 */
public class KSpriteStar extends KSprite implements KConstant {

	// 時間
	private		int		time		= 0;

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 */
	public KSpriteStar(KPanel panel){

		super(panel);

		// 初期値
		intX = 600;
		intY =   0;

	} // end KSpriteStar

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * </pre>
	 */
	public void run(){

		// 時間を進める
		time++;

		// 移動
		intX = intX - 8;
		intY = intY + 4;

		// 見えなくなったら
		if(intX < -getWidth()){
			// 自分を消す
			super.removeSprite();
		}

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

		if(time % 4 >= 2){
			return;
		}

		// スーパークラス呼出し
		super.paint(g);

	} // end paint

}
