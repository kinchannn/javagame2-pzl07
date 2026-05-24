import java.awt.*;

/**
 * スコアブロック.
 */
public class KSpriteBlockScore extends KSprite implements KConstant {

	/**
	 * 時間.
	 */
	private		int			time		= 0;

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 */
	public KSpriteBlockScore(KPanel panel){

		super(panel);

	} // end KSpriteBlockScore

	/**
	 * ステージクリア.
	 */
	public void clearStage(){
		this.time = 60;
	}

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * </pre>
	 */
	public void run(){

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

		// ステージクリアイベント中の場合、
		if(time > 0){

			// 時間を進める
			time--;

			// 背景色を変更
			if(time % 2 == 1){

				// 色を設定
				g.setColor(Color.yellow);

				// 矩形を描画
				g.fillRect(intX, intY, 32, 32);

			} // end if 背景色を変更

		} // end if ステージクリアイベント中の場合

		// スーパークラスを呼び出す
		super.paint(g);

	} // end paint

}
