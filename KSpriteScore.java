import java.awt.*;

/**
 * スコア.
 */
public class KSpriteScore extends KSprite implements KConstant {

	/**
	 * 表示する幅.
	 */
	private		int		WIDTH			= 32 * BLOCK_COL_COUNT;

	/**
	 * 表示中のスコア.
	 */
	private		int		scoreDisplay	= 0;

	/**
	 * スコア（本当のスコア）.
	 */
	private		int		score			= 0;

	/**
	 * 表示幅.
	 */
	private		int		widthShow		= 0;

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 */
	public KSpriteScore(KPanel panel){

		super(panel);

		// 初期値
		intX = 32;
		intY = 14;

	} // end KSpriteScore

	/**
	 * スコア設定.
	 * <pre>
	 * スコアを設定してください。
	 * </pre>
	 * @param score スコア
	 */
	public void setScore(int score){

		// 保持
		this.score = score;

	}

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * </pre>
	 */
	public void run(){

		// １万点で割った余りを求める
		int scoreAmari = score % 10000;

		//
		// 表示中のスコアを再計算
		//

		// スコアに変更がない場合、
		if(scoreDisplay == scoreAmari){
			// リターン
			return;

		// スコアが加算されている場合、
		}else if(scoreDisplay < scoreAmari){
			// 表示中のスコアを加算
			scoreDisplay = scoreDisplay + 16;

			// 表示中のスコアがスコアを超えてしまった場合、
			if(scoreDisplay > scoreAmari){
				// 表示中のスコアを修正
				scoreDisplay = scoreAmari;
			}

		// スコアが加算されている場合
		}else{
			// 表示中のスコアを0に戻す
			scoreDisplay = 0;

		} // end if

		// 表示幅を計算
		widthShow = (int)(this.WIDTH * ((float)scoreDisplay / 10000));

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

		g.drawImage(super.getImage(), intX, intY, 32 + widthShow, intY + getHeight(),
						0, 0, widthShow, getHeight(), panel);

	} // end paint

}
