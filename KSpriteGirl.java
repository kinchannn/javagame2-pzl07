import java.awt.*;

/**
 * 女の子.
 */
public class KSpriteGirl extends KSprite implements KConstant {

	// 時間
	private		int		time		= 0;

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 */
	public KSpriteGirl(KPanel panel){

		super(panel);

		// 初期値
		intX = 600;
		intY = 300;

	} // end KSpriteGirl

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
		if(time < 30){
			intX = intX - 8;
		}else if(time < 60){
			// そのまま止める
		}else if(time < 90){
			intX = intX + 8;
		}else{
			// 自分を消す
			super.removeSprite();
		}

	} // end run

}
