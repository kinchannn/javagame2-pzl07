import java.awt.*;

/**
 * レインボー.
 */
public class KSpriteRainbow extends KSprite implements KConstant {

	// フェーズ
	private		int		phase			= 0;

	// 時間
	private		int		time			= 0;

	// 分割時間
	private		float	SPLIT			= 20.0f;

	// 表示領域Ｙ
	private		int		HEIGHT_DRAW		= 320;

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 */
	public KSpriteRainbow(KPanel panel){

		super(panel);

		// 初期値
		intX = 0;
		intY = 200;

	} // end KSpriteRainbow

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * </pre>
	 */
	public void run(){

		// 時間を進める
		time++;

		// フェーズ計算
		if(time >= (int)SPLIT){
			phase++;
			time = 0;
		}

		// 終わったら、
		if(phase == 3){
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

		// フェーズ毎に表示処理を分ける
		switch(phase){

			case 0:

				g.drawImage(super.getImage(), intX, intY, (int)(time / SPLIT * WIDTH), intY + HEIGHT_DRAW,
								0, 0, (int)(time / SPLIT * getWidth()), getHeight(), panel);

				break;

			case 1:

				g.drawImage(super.getImage(), intX, intY, WIDTH, intY + HEIGHT_DRAW,
								0, 0, getWidth(), getHeight(), panel);

				break;

			case 2:

				g.drawImage(super.getImage(), (int)(time / SPLIT * WIDTH), intY, WIDTH, intY + HEIGHT_DRAW,
								(int)(time / SPLIT * getWidth()), 0, getWidth(), getHeight(), panel);

				break;

			default:
				break;

		} // end switch

	} // end paint

}
