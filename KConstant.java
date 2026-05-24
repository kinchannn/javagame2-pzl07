/**
 * 定数クラス（インターフェース）.
 */
public interface KConstant {

	/**
	 * ブロック数.
	 */
	public	final	int		BLOCK_ROW_COUNT		= 10;
	public	final	int		BLOCK_COL_COUNT		= 15;

	/**
	 * ブロック基準位置.
	 */
	public	final	int		POS_X		=  32;
	public	final	int		POS_Y		= 192;

	/**
	 * 画面大きさ.
	 */
	public	final	int		WIDTH		= 32 * BLOCK_COL_COUNT + 64;
	public	final	int		HEIGHT		= 32 * BLOCK_ROW_COUNT + POS_Y + 32;

	/**
	 * スプライト層.
	 */
	public	final	int		LAYOUT_COUNT		= 6;

	public	final	int		LAYOUT_SENTAKU		= 5;
	public	final	int		LAYOUT_BLK1			= 4;
	public	final	int		LAYOUT_BLK0			= 3;
	public	final	int		LAYOUT_HAIKEI2		= 2;
	public	final	int		LAYOUT_HAIKEI1		= 1;
	public	final	int		LAYOUT_HAIKEI0		= 0;

	/**
	 * チェック−未チェック.
	 */
	public	final	int		CHECK_NO_CHECK		= 0;

	/**
	 * チェック−削除／削除候補.
	 */
	public	final	int		CHECK_DELETE		= 1;

	/**
	 * チェック−残す.
	 */
	public	final	int		CHECK_LEAVE			= 2;

	/**
	 * 制限時間.
	 */
	public	final	int		LIMIT_INIT			= 3659;

	/**
	 * 星の数.
	 */
	public	final	int		COUNT_STAR			= 3;

	/**
	 * レインボーの数.
	 */
	public	final	int		COUNT_RAINBOW		= 2;

}
