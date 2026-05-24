import java.awt.*;
import java.awt.event.*;
import java.awt.image.*;
import java.io.*;
import javax.swing.*;
import java.util.*;

/**
 * コントロールクラス.
 */
public class KCtrlPZL extends KCtrl implements KConstant {

	/**
	 * フェーズ.
	 */
	private final int PHASE_INIT		= 0;
	private final int PHASE_TITLE		= 1;
	private final int PHASE_STAGE_START	= 2;
	private final int PHASE_RUN			= 3;
	private final int PHASE_FAIL		= 4;
	private final int PHASE_END			= 5;
	private final int PHASE_STOP		= -1;

	/**
	 * 落下速度.
	 */
	private final int SPEED				= 16;

	/**
	 * 追加ブロックを追加するまでの時間.
	 */
	private final int TIME_ADD_BLOCK	= 2;

	/**
	 * 星ステージ.
	 */
	private final int STAGE_STAR	= 5;

	/**
	 * レインボーステージ.
	 */
	private final int STAGE_RAINBOW		= 7;

	/**
	 * 最終ステージ.
	 */
	private final int STAGE_LAST		= 10;

	/**
	 * パネル.
	 */
	private		KPanel				panel				= null;

	/**
	 * イメージ.
	 */
	private		BufferedImage		imageBackground1	= null;
	private		BufferedImage		imageBackground2	= null;
	private		BufferedImage		imageBackground3	= null;
	private		BufferedImage		imageBlock00_01		= null;
	private		BufferedImage		imageBlock00_02		= null;
	private		BufferedImage		imageBlock00_03		= null;
	private		BufferedImage		imageBlock01		= null;
	private		BufferedImage		imageBlock02		= null;
	private		BufferedImage		imageBlock03		= null;
	private		BufferedImage		imageBlock04		= null;
	private		BufferedImage		imageBlock05		= null;
	private		BufferedImage		imageBlock06		= null;
	private		BufferedImage		imageBlock07		= null;
	private		BufferedImage		imageBlock08		= null;
	private		BufferedImage		imageBlock09		= null;
	private		BufferedImage		imageBlock10		= null;
	private		BufferedImage		imageBlock11		= null;
	private		BufferedImage		imageBlockAA		= null;
	private		BufferedImage		imageKakomuX		= null;
	private		BufferedImage		imageKakomuY		= null;
	private		BufferedImage		imageStar			= null;
	private		BufferedImage		imageGirl			= null;
	private		BufferedImage		imageRainbow		= null;
	private		BufferedImage		imageScore			= null;
	private		BufferedImage		imageLimit			= null;
	private		BufferedImage		imageBlockLimit		= null;
	private		BufferedImage		imageBlockScore		= null;

	/**
	 * スプライト.
	 * 全体的に表示等されるスプライトは、ここで管理する。
	 */
	private		KSpriteBackground	spriteBackground	= null;

	/**
	 * 移動用スプライトブロック.
	 */
	private		KSpriteKakomuX		sprKakomuX			= null;
	private		KSpriteKakomuY		sprKakomuY			= null;

	/**
	 * 星スプライトブロック一覧.
	 */
	private		KSpriteBlock01[]	sprBrockStars		= null;

	/**
	 * 星スプライト.
	 */
	private		KSpriteStar			sprStar				= null;

	/**
	 * 女の子スプライト.
	 */
	private		KSpriteGirl			sprGirl				= null;

	/**
	 * レインボースプライトブロック一覧.
	 */
	private		KSpriteBlock01[]	sprBrockRainbows	= null;

	/**
	 * レインボースプライト.
	 */
	private		KSpriteRainbow		sprRainbow			= null;

	/**
	 * スコアスプライト.
	 */
	private		KSpriteScore		sprScore			= null;
	private		KSpriteBlockScore	sprBlockScore		= null;

	/**
	 * 時間スプライト.
	 */
	private		KSpriteLimit		sprLimit			= null;
	private		KSpriteBlockLimit	sprBlockLimit		= null;

	/**
	 * テキスト.
	 */
	private		KTextTitle			kTextTitle			= null;
	private		KText				kTextStart			= null;
	private		KText				kTextBy				= null;
	private		KText				kTextEnd			= null;
	private		KText				kTextScoreHigh		= null;
	private		KText				kTextScore			= null;
	private		KText				kTextStage			= null;
	private		KText				kTextLimit			= null;
	private		KText				kTextMessage		= null;

	/**
	 * スプライトブロック一覧.
	 */
	private		KSpriteBlock01[][]	sprBlocks			= new KSpriteBlock01[BLOCK_ROW_COUNT][BLOCK_COL_COUNT];

	/**
	 * 追加ブロック.
	 */
	private		int[]				addBlocks			= new int[BLOCK_COL_COUNT];

	/**
	 * 落下中スプライトブロック一覧.
	 */
	private		ArrayList<KSpriteBlock01>	sprFallBlockLst		= new ArrayList<KSpriteBlock01>(100);

	/**
	 * 削除時間一覧.
	 */
	private		ArrayList<String>		timeLst				= new ArrayList<String>();

	/**
	 * 削除スプライトブロック一覧一覧.
	 */
	private		ArrayList<ArrayList<KSpriteBlock01>>	deleteSprBlockLstLst		= new ArrayList<ArrayList<KSpriteBlock01>>();

	/**
	 * フェーズ.
	 */
	private		int					phase				= PHASE_INIT;

	/**
	 * スコア.
	 */
	private		int					score				= 0;

	/**
	 * ハイスコア.
	 */
	private		int					scoreHigh			= 10000;

	/**
	 * ステージ.
	 */
	private		int					stage				= 1;

	/**
	 * 時間.
	 */
	private		int					time				= 0;

	/**
	 * 制限時間.
	 */
	private		int					limit				= 0;

	/**
	 * 星の数.
	 */
	private		int					countStar			= 0;

	/**
	 * レインボーの数.
	 */
	private		int					countRainbow		= 0;

	/**
	 * マウスアダプタ.
	 */
	private		KCPMouseAdapter		kcpMouseAdapter		= null;

	/**
	 * 選んでいるブロック位置.
	 */
	private		int					selectRow0			= -1;
	private		int					selectCol0			= -1;
	private		int					selectRow1			= -1;
	private		int					selectCol1			= -1;

	/**
	 * 選んでいるマウス位置.
	 */
	private		int					x0					= -1;
	private		int					y0					= -1;

	/**
	 * チェックブロック一覧.
	 */
	private		ArrayList<KSpriteBlock01> checkLst = new ArrayList<KSpriteBlock01>();

	/**
	 * 音楽.
	 */
	private		KSoundMidi				midiTitle		= null;
	private		KSoundMidi				midiGame		= null;
	private		KSoundMidi				midiHurryup		= null;

	private		KSoundWave				waveTitle		= null;
	private		KSoundWave				waveCredit		= null;
	private		KSoundWave				waveReady		= null;
	private		KSoundWave				waveGo			= null;
	private		KSoundWave				waveClick		= null;
	private		KSoundWave				waveDelete		= null;
	private		KSoundWave				waveStar		= null;
	private		KSoundWave				waveRainbow		= null;
	private		KSoundWave				waveHurryup		= null;
	private		KSoundWave				waveRoundup		= null;
	private		KSoundWave				wave100man		= null;
	private		KSoundWave				wave10man		= null;
	private		KSoundWave				waveFail		= null;
	private		KSoundWave				waveGameOver	= null;
	private		KSoundWave				waveKin			= null;

	/**
	 * コンストラクタ.
	 * @param con コンテナ
	 */
	public KCtrlPZL(Container con){

		super(con);

		try{

			// パネルを生成
			panel = new KPanel(this);

			// パネルのサイズを設定
			panel.setSize(KConstant.WIDTH, KConstant.HEIGHT);
			panel.setPreferredSize(new Dimension(KConstant.WIDTH, KConstant.HEIGHT));

			// スプライト層の数を設定
			panel.setLayoutCount(LAYOUT_COUNT);

			// イメージを取得
			imageBackground1 = KImage.getImage("image\\imageBackground1.jpg");
			imageBackground2 = KImage.getImage("image\\imageBackground2.jpg");
			imageBackground3 = KImage.getImage("image\\imageBackground3.jpg");
			imageBlock00_01 = KImage.getImage("image\\imageBlock00_01.gif");
			imageBlock00_02 = KImage.getImage("image\\imageBlock00_02.gif");
			imageBlock00_03 = KImage.getImage("image\\imageBlock00_03.gif");
			imageBlock01 = KImage.getImage("image\\imageBlock01.gif");
			imageBlock02 = KImage.getImage("image\\imageBlock02.gif");
			imageBlock03 = KImage.getImage("image\\imageBlock03.gif");
			imageBlock04 = KImage.getImage("image\\imageBlock04.gif");
			imageBlock05 = KImage.getImage("image\\imageBlock05.gif");
			imageBlock06 = KImage.getImage("image\\imageBlock06.gif");
			imageBlock07 = KImage.getImage("image\\imageBlock07.gif");
			imageBlock08 = KImage.getImage("image\\imageBlock08.gif");
			imageBlock09 = KImage.getImage("image\\imageBlock09.gif");
			imageBlock10 = KImage.getImage("image\\imageBlock10.gif");
			imageBlock11 = KImage.getImage("image\\imageBlock11.gif");
			imageBlockAA = KImage.getImage("image\\imageBlockAA.gif");
			imageKakomuX = KImage.getImage("image\\imageKakomuX.gif");
			imageKakomuY = KImage.getImage("image\\imageKakomuY.gif");
			imageStar = KImage.getImage("image\\imageStar.gif");
			imageGirl = KImage.getImage("image\\imageGirl.gif");
			imageRainbow = KImage.getImage("image\\imageRainbow.gif");
			imageScore = KImage.getImage("image\\imageScore.jpg");
			imageLimit = KImage.getImage("image\\imageLimit.jpg");
			imageBlockScore = KImage.getImage("image\\imageBlockScore.gif");
			imageBlockLimit = KImage.getImage("image\\imageBlockLimit.gif");

			// イメージをスプライトに登録する
			KSpriteBackground.setImage(KSpriteBackground.class, new BufferedImage[]{imageBackground1, imageBackground2, imageBackground3});
			KSpriteBlock00.setImage(KSpriteBlock00.class, new BufferedImage[]{imageBlock00_01, imageBlock00_02, imageBlock00_03});
			KSpriteBlock01.setImage(KSpriteBlock01.class, new BufferedImage[]{imageBlock01, imageBlock02, imageBlock03, imageBlock04, imageBlock05,
																				imageBlock06, imageBlock07, imageBlock08, imageBlock09, imageBlock10,
																				imageBlock11});
			KSpriteBlockAA.setImage(KSpriteBlockAA.class, imageBlockAA);
			KSpriteKakomuX.setImage(KSpriteKakomuX.class, imageKakomuX);
			KSpriteKakomuY.setImage(KSpriteKakomuY.class, imageKakomuY);
			KSpriteStar.setImage(KSpriteStar.class, imageStar);
			KSpriteGirl.setImage(KSpriteGirl.class, imageGirl);
			KSpriteRainbow.setImage(KSpriteRainbow.class, imageRainbow);
			KSpriteScore.setImage(KSpriteScore.class, imageScore);
			KSpriteLimit.setImage(KSpriteLimit.class, imageLimit);
			KSpriteBlockScore.setImage(KSpriteBlockScore.class, imageBlockScore);
			KSpriteBlockLimit.setImage(KSpriteBlockLimit.class, imageBlockLimit);

			// 背景生成
			spriteBackground = new KSpriteBackground(panel);

			//
			// 各テキストを生成
			//

			kTextTitle = new KTextTitle(panel, 0, 0);

			kTextStart = new KText(panel, 176, 400);
			kTextStart.setFont(new Font("HG丸ｺﾞｼｯｸM-PRO", Font.PLAIN, 16));
			kTextStart.setText("CLICK MOUSE BUTTON");

			kTextBy = new KText(panel, 200, 480);
			kTextBy.setFont(new Font("ＭＳ ゴシック", Font.PLAIN, 12));
			kTextBy.setText("PROGRAMED  BY  KIN");

			kTextEnd = new KText(panel, 200, 100);
			kTextEnd.setFont(new Font("HG丸ｺﾞｼｯｸM-PRO", Font.BOLD, 24));
			kTextEnd.setText("GAME OVER");

			kTextScoreHigh = new KText(panel, 50, 10);
			panel.addText("HIGH-SCORE", kTextScoreHigh);

			kTextScore = new KText(panel, 200, 10);
			panel.addText("SCORE", kTextScore);

			kTextStage = new KText(panel, 350, 10);
			panel.addText("STAGE", kTextStage);

			kTextLimit = new KText(panel, 350, 42);
			panel.addText("LIMIT", kTextLimit);

			kTextMessage = new KText(panel, 240, 100);
			kTextMessage.setFont(new Font("HG丸ｺﾞｼｯｸM-PRO", Font.BOLD, 24));

			// 星生成
			sprBrockStars = new KSpriteBlock01[COUNT_STAR];
			for(int i = 0; i < COUNT_STAR; i++){
				sprBrockStars[i] = new KSpriteBlock01(panel, STAGE_STAR);
				sprBrockStars[i].setY(this.getYSprBlock(BLOCK_ROW_COUNT));
				sprBrockStars[i].setX(this.getXSprBlock(-1) + 32 * i);
			}

			// レインボー生成
			sprBrockRainbows = new KSpriteBlock01[COUNT_RAINBOW];
			for(int i = 0; i < COUNT_RAINBOW; i++){
				sprBrockRainbows[i] = new KSpriteBlock01(panel, STAGE_RAINBOW);
				sprBrockRainbows[i].setY(this.getYSprBlock(BLOCK_ROW_COUNT));
				sprBrockRainbows[i].setX(this.getXSprBlock(2) + 32 * i);
			}

			// 囲むスプライト生成
			sprKakomuX = new KSpriteKakomuX(panel);
			sprKakomuY = new KSpriteKakomuY(panel);

			// スコア生成
			sprScore = new KSpriteScore(panel);
			sprBlockScore = new KSpriteBlockScore(panel);

			// 時間生成
			sprLimit = new KSpriteLimit(panel);
			sprBlockLimit = new KSpriteBlockLimit(panel);

			// 時間スタート
			sprBlockLimit.start();

			// マウスアダプタ生成
			kcpMouseAdapter = new KCPMouseAdapter();

			// マウスアダプタをパネルに登録
			panel.addMouseListener(kcpMouseAdapter);
			panel.addMouseMotionListener(kcpMouseAdapter);

			// 音楽オブジェクトを生成
			waveTitle = new KSoundWave(this, "sound\\Title.wav", false);
			waveCredit = new KSoundWave(this, "sound\\CREDIT_GameStart.WAV", false);
			waveReady = new KSoundWave(this, "sound\\Ready.WAV", false);
			waveGo = new KSoundWave(this, "sound\\Go.WAV", false);
			waveClick = new KSoundWave(this, "sound\\Click.WAV", false);
			waveDelete = new KSoundWave(this, "sound\\ERASE.WAV", false);
			waveStar = new KSoundWave(this, "sound\\STAR_RAINBOW2.wav", false);
			waveRainbow = new KSoundWave(this, "sound\\RainbowStar.wav", false);
			waveHurryup = new KSoundWave(this, "sound\\HurryUP.WAV", false);
			waveRoundup = new KSoundWave(this, "sound\\ROUNDUP.WAV", false);
			wave100man = new KSoundWave(this, "sound\\score100man.wav", false);
			wave10man = new KSoundWave(this, "sound\\score10man.wav", false);
			waveFail = new KSoundWave(this, "sound\\GAMEOVER_SE.WAV", false);
			waveGameOver = new KSoundWave(this, "sound\\GameOVER.wav", false);
			waveKin = new KSoundWave(this, "sound\\PresentedByKin.wav", false);

		// エラーの場合、
		}catch(Exception ex){
			// スタックトレース出力
			ex.printStackTrace();
			// エラーを表示
			JOptionPane.showMessageDialog(null, ex.toString());
		}

	} // end KCtrlPZL

	/**
	 * 開始.
	 * <pre>
	 * 当オブジェクトの処理を開始します。
	 * </pre>
	 */
	public void start(){

		// パネルにフォーカスを当てる
		panel.requestFocus();

		// パネルを開始する
		panel.start();

		// 初期化フェーズへ
		this.phase = PHASE_INIT;

	} // end start

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * </pre>
	 */
	synchronized public void run(){

		// フェーズ分け
		switch(this.phase){

			// 初期化フェーズ
			case PHASE_INIT:

				// スコア
				score = 0;

				// ステージ
				stage = 1;

				// 時間初期化
				time = 0;

				// 制限時間初期化
				limit = LIMIT_INIT;

				// 星の数初期化
				countStar = 0;

				// レインボーの数初期化
				countRainbow = 0;

				// ブロックのスプライト層を初期化
				panel.initKSpriteLstInLayout(LAYOUT_SENTAKU);
				panel.initKSpriteLstInLayout(LAYOUT_BLK0);
				panel.initKSpriteLstInLayout(LAYOUT_BLK1);

				// 背景のスプライト層を初期化
				panel.initKSpriteLstInLayout(LAYOUT_HAIKEI0);
				panel.initKSpriteLstInLayout(LAYOUT_HAIKEI1);
				panel.initKSpriteLstInLayout(LAYOUT_HAIKEI2);

				// スプライトグループ初期化
				panel.initSpriteGroup();

				// スプライトブロック一覧初期化.
				sprBlocks = new KSpriteBlock01[BLOCK_ROW_COUNT][BLOCK_COL_COUNT];
				// 追加ブロック初期化
				addBlocks = new int[BLOCK_COL_COUNT];
				// 落下中スプライトブロック一覧初期化
				sprFallBlockLst		= new ArrayList<KSpriteBlock01>(100);
				// 削除時間一覧初期化
				timeLst				= new ArrayList<String>();
				// 削除スプライトブロック一覧一覧初期化
				deleteSprBlockLstLst		= new ArrayList<ArrayList<KSpriteBlock01>>();
				// チェックブロック一覧初期化
				checkLst = new ArrayList<KSpriteBlock01>();

				// 背景を登録
				panel.addSprite(LAYOUT_HAIKEI0, spriteBackground);

				// スコアを登録
				panel.addSprite(LAYOUT_HAIKEI2, sprScore);

				// スコアを設定
				sprScore.setScore(time);

				// 時間を登録
				panel.addSprite(LAYOUT_HAIKEI2, sprLimit);

				// 時間スタート
				sprBlockLimit.start();
				// 時間ブロックに設定
				sprBlockLimit.setHurryup(false);

				// スコアを設定
				// （とりあえずは見せない状態にする）
				sprScore.setScore(0);

				// タイトル表示
				panel.addText("TITLE", kTextTitle);
				panel.addText("START", kTextStart);
				panel.addText("BY", kTextBy);

				// 各テキストを最新化
				kTextScoreHigh.setText("HIGH-SCORE : " + Integer.toString(scoreHigh));

				// スコア初期化
				kTextScore.setText("SCORE : " + Integer.toString(score));

				// ステージ初期化
				kTextStage.setText("STAGE : " + Integer.toString(stage));

				// 時間初期化
				kTextLimit.setText("LIMIT : " + Integer.toString(limit / 60));

				// 音楽オブジェクトを生成
				midiTitle = new KSoundMidi(this, "sound\\PZL_Title.mid", true);
				midiGame = new KSoundMidi(this, "sound\\Pazz.MID", true);
				midiHurryup = new KSoundMidi(this, "sound\\Pazz_hurryup.MID", true);

				//
				// 壁を作成
				//

				// 縦ループ
				for(int row = 0; row < 17; row++){

					if(row != 1){
						KSpriteBlockAA kSpriteBlockAA = new KSpriteBlockAA(panel);
						panel.addSprite(LAYOUT_HAIKEI1, kSpriteBlockAA);
						kSpriteBlockAA.setY(row * 32);
					}else{
						panel.addSprite(LAYOUT_HAIKEI1, sprBlockLimit);
						sprBlockLimit.setY(row * 32);
					}

					if(row != 0){
						KSpriteBlockAA kSpriteBlockAA = new KSpriteBlockAA(panel);
						panel.addSprite(LAYOUT_HAIKEI1, kSpriteBlockAA);
						kSpriteBlockAA.setX(512);
						kSpriteBlockAA.setY(row * 32);
					}else{
						panel.addSprite(LAYOUT_HAIKEI1, sprBlockScore);
						sprBlockScore.setX(512);
						sprBlockScore.setY(row * 32);
					}

				} // ewd for 縦ループ

				// 横ループ
				for(int col = 0; col < 17; col++){

					KSpriteBlockAA kSpriteBlockAA = new KSpriteBlockAA(panel);
					panel.addSprite(LAYOUT_HAIKEI1, kSpriteBlockAA);
					kSpriteBlockAA.setX(col * 32);
					kSpriteBlockAA.setY(512);

				} // ewd for 横ループ

				// 音楽をスタート
				midiTitle.start();

				// タイトル表示フェーズへ
				this.phase = PHASE_TITLE;

				break;

			// タイトル表示フェーズ
			case PHASE_TITLE:

				time++;

				// タイトルが始まって2秒経ったら
				if(time == 120){

					// 星生成
					sprStar = new KSpriteStar(panel);

					// 星を表示
					panel.addSprite(LAYOUT_SENTAKU, sprStar);

					// 効果音をスタート
					waveTitle.start();

				}

				break;

			// ステージ開始フェーズ
			case PHASE_STAGE_START:

				time++;

				// 音楽をスタート
				if(time == 60){

					// 効果音をスタート
					waveCredit.start();

				// READY
				}else if(time == 120){

					// タイトルを削除
					panel.removeText("TITLE");
					panel.removeText("START");
					panel.removeText("BY");

					// 背景を変更する
					spriteBackground.setImage(0);

					// ブロック初期化
					initBlocks();

					// 場所修正
					kTextMessage.setX(216);

					// READY
					kTextMessage.setText("READY");

					// READY表示
					panel.addText("MESSAGE", kTextMessage);

					// 効果音をスタート
					waveReady.start();

				// GO!
				}else if(time == 240){

					// 場所修正
					kTextMessage.setX(240);

					// GO!
					kTextMessage.setText("GO!");

					// 効果音をスタート
					waveGo.start();

				// 本当にGO!
				}else if(time == 300){

					// GO!削除
					panel.removeText("MESSAGE");

					// 音楽をスタート
					midiGame.start();

					// 時間初期化
					time = 0;

					// 通常フェーズへ
					this.phase = PHASE_RUN;

				}

				break;

			// 通常フェーズ
			case PHASE_RUN:

				// 時間を進める
				time++;

				//
				// 追加ブロックを落下させる
				//

				// 時間がきた場合、
				if(time % TIME_ADD_BLOCK == 0){

					// 列数分、ループ
					for(int col = 0; col < BLOCK_COL_COUNT; col++){

						// 追加ブロックがある場合、
						if(addBlocks[col] > 0){

							// 追加ブロックをひとつ減らす
							addBlocks[col]--;

							// 新しいブロック色を取得
							int block = getNewBlock();

							// 落下中スプライトブロック生成
							KSpriteBlock01 sprFallBlock = new KSpriteBlock01(panel, block);

							// XY座標設定
							sprFallBlock.setX(col * 32 + 32);
							sprFallBlock.setY(-32);

							// 落下中スプライトブロック一覧に追加
							sprFallBlockLst.add(sprFallBlock);

							// パネルにブロックを追加
							panel.addSprite(LAYOUT_BLK0, sprFallBlock);

						} // end if 追加ブロックがある場合

					} // 列数分、ループ

				} // end if 時間がきた場合

				//
				// 落下中ブロック処理
				//

				// 落下中スプライトブロック一覧の件数分、ループ
				for(int i = 0; i < sprFallBlockLst.size(); i++){

					// 落下中スプライトブロックを取得
					KSpriteBlock01 sprFallBlock = sprFallBlockLst.get(i);

					// XY座標を取得
					int y = sprFallBlock.getY();
					int x = sprFallBlock.getX();

					// 落下させる
					y = y + SPEED;

					// Y座標設定
					sprFallBlock.setY(y);

					// まだ上のほうで落下中の場合、
					if(y < POS_Y){
						// コンティニュー
						continue;
					}

					// 下のブロックがあるかチェックする必要が無い場合、
					if(y % 32 != 0){
						// コンティニュー
						continue;
					}

					// 行列位置取得
					int row = getRow(y);
					int col = getCol(x);

					// 一番下まで来た場合、
					//   または、落下中ブロックの下にブロックがある場合
					if(row == BLOCK_ROW_COUNT - 1 || sprBlocks[row + 1][col] != null){

						// 落下中スプライトブロック一覧より削除
						sprFallBlockLst.remove(i);

						// ループをひとつ戻す
						i--;

						// スプライトブロック一覧に設定
						sprBlocks[row][col] = sprFallBlock;

						// チェックブロック一覧に入っていなければ、
						if(!checkLst.contains(sprFallBlock)){
							// チェックブロック一覧に追加
							this.checkLst.add(sprFallBlock);
							checkLst.add(sprFallBlock);
						}

					} // end if 落下中ブロックの下にブロックがある場合

				} // end for 落下中スプライトブロック一覧の件数分、ループ

				//
				// チェック
				//

				// 落下中スプライトブロックが全て無くなった場合、
				if(sprFallBlockLst.size() == 0){

					// チェックし、削除スプライトブロック一覧を取得
					ArrayList<KSpriteBlock01> deleteSprBlockLst = check(checkLst);

					// 削除ブロックが取得できた場合、
					if(deleteSprBlockLst != null){

						// 削除時間一覧に追加
						timeLst.add("0");

						// 削除スプライトブロック一覧一覧に追加
						deleteSprBlockLstLst.add(deleteSprBlockLst);

					} // end if 削除ブロックが取得できた場合

					// チェックブロックを初期化
					this.checkLst.clear();

				} // end if チェックが必要な場合、

				//
				// 削除処理
				//

				// 時間一覧の件数分、ループ
				for(int i = 0; i < timeLst.size(); i++){

					// 時間を取得
					int time = Integer.parseInt(timeLst.get(i));

					// 時間を＋１
					time++;

					// 時間を設定
					timeLst.set(i, String.valueOf(time));

					// 削除のはじめの時、
					if(time == 1){

						// 効果音をスタート
						waveDelete.start();

					// イメージ変更時間が来た場合、
					}else if(time == 10 || time == 20){

						int deleteStage = 0;
						if(time == 10){
							deleteStage = 1;
						}else{
							deleteStage = 2;
						}

						// 削除一覧を取得
						ArrayList<KSpriteBlock01> deleteSprBlockLst = deleteSprBlockLstLst.get(i);

						// 削除一覧の件数分、ループ
						for(int j = 0; j < deleteSprBlockLst.size(); j++){

							// 削除スプライトブロックを取得
							KSpriteBlock01 sprBlock = deleteSprBlockLst.get(j);

							// 削除段階を設定する
							sprBlock.setDeleteStage(deleteStage);

						} // end for 削除一覧の件数分、ループ

					// スプライト削除時間が来た場合、
					}else if(time == 30){

						// 削除スプライトブロック一覧を取得
						ArrayList<KSpriteBlock01> deleteSprBlockLst = deleteSprBlockLstLst.get(i);

						// 削除スプライトブロック一覧の件数分、ループ
						for(int j = 0; j < deleteSprBlockLst.size(); j++){

							// 削除スプライトブロックを取得
							KSpriteBlock01 sprBlock = deleteSprBlockLst.get(j);

							// スプライトを削除
							sprBlock.removeSprite();

							// 落下中スプライトブロック一覧に登録されている場合、
							if(sprFallBlockLst.indexOf(sprBlock) != -1){

								// 落下中スプライトブロック一覧から削除
								sprFallBlockLst.remove(sprBlock);

							// 落下中スプライトブロック一覧に登録されていない場合、
							// （止まっている場合）
							}else{

								// 表示位置取得
								int y = sprBlock.getY();
								int x = sprBlock.getX();

								// 行列位置取得
								int row = getRow(y);
								int col = getCol(x);

								// スプライトブロック一覧から削除
								sprBlocks[row][col] = null;

								// 上のブロック分、ループ
								for(int row1 = row - 1; row1 >= 0; row1--){

									// スプライトブロックを取得
									sprBlock = sprBlocks[row1][col];

									// スプライトブロックが存在する場合、
									if(sprBlock != null){

										// スプライトブロック一覧より削除
										sprBlocks[row1][col] = null;

										// 落下中スプライトブロック一覧に追加
										sprFallBlockLst.add(sprBlock);

										// チェックブロック一覧に含まれている場合、
										if(this.checkLst.contains(sprBlock)){
											// チェックブロック一覧から削除
											// 移動を始めたので、チェック対象から外す
											this.checkLst.remove(sprBlock);
										}

									} // end if スプライトブロックが存在する場合

								} // end for 上のブロック分、ループ

							} // end if 落下中スプライトブロック一覧に登録されていない場合

						} // end for 削除スプライトブロック一覧の件数分、ループ

						// 削除スプライトブロック一覧の件数分、ループ
						for(int j = 0; j < deleteSprBlockLst.size(); j++){

							// 削除スプライトブロックを取得
							KSpriteBlock01 sprBlock = deleteSprBlockLst.get(j);

							// 表示位置取得
							int x = sprBlock.getX();

							// 追加ブロック一覧に追加
							addBlocks[getCol(x)]++;

							// スコアを加算
							addScore(10);

						} // end for 削除スプライトブロック一覧の件数分、ループ

						// 時間一覧から削除
						timeLst.remove(i);

						// 削除スプライトブロック一覧一覧から削除
						deleteSprBlockLstLst.remove(i);

						// ループをひとつ戻す
						i--;

					} // end if スプライト削除時間が来た場合

				} // end for 時間一覧の件数分、ループ

				// 制限時間計算
				limit--;

				// 時間が０以上の場合、
				if(limit >= 0){

					// 制限時間表示
					kTextLimit.setText("LIMIT : " + Integer.toString(limit / 60));

					// 時間を設定
					sprLimit.setLimit(limit);

					// 時間が15秒になった場合、
					if(limit == 900){
						// 音楽をストップ
						midiGame.stop();
						// 演奏位置初期化
						midiHurryup.init();
						// 効果音をスタート
						waveHurryup.start();
						// 音楽をスタート
						midiHurryup.start();
						// 時間ブロックに設定
						sprBlockLimit.setHurryup(true);
					}

				// 時間がマイナスの場合、
				}else{

					// 制限時間初期化
					limit = 180;

					// 音楽をストップ
					midiGame.stop();
					midiHurryup.stop();

					// 時間スプライトをストップ
					sprBlockLimit.stop();

					// 失敗フェーズへ
					this.phase = PHASE_FAIL;

				} // end if 時間がマイナスの場合

				break;

			// 失敗フェーズ
			case PHASE_FAIL:

				// 制限時間計算
				limit--;

				// 失敗してから1秒
				if(limit == 120){
					// 効果音をスタート
					waveFail.start();
				}

				// 時間がマイナスの場合、
				if(limit < 0){

					// 制限時間初期化
					limit = 600;

					// ゲームオーバーを表示
					panel.addText("GAME OVER", kTextEnd);

					// 効果音をスタート
					waveGameOver.start();

					// ゲームオーバーフェーズへ
					this.phase = PHASE_END;

				} // end if 時間がマイナスの場合

				break;

			// ゲームオーバーフェーズ
			case PHASE_END:

				// 制限時間計算
				limit--;

				// ゲームオーバーの音楽が流れた後、
				if(limit == 180){

					// 効果音をスタート
					waveKin.start();

				// 時間がマイナスの場合、
				}else if(limit < 0){

					// ゲームオーバーを消す
					panel.removeText("GAME OVER");

					// 初期化フェーズへ
					this.phase = PHASE_INIT;

				} // end if 時間がマイナスの場合

				break;

			default:
				break;

		} // end switch フェーズ分け

	} // end run

	/**
	 * チェック.
	 * <pre>
	 * 削除できるブロックがある場合は、ArrayListを返却します。
	 * 削除できるブロックがない場合は、nullを返却します。
	 * </pre>
	 * @param checkLst チェックブロック一覧
	 * @return ArrayList<KSpriteBlock01> 削除スプライトブロック一覧
	 */
	private ArrayList<KSpriteBlock01> check(ArrayList<KSpriteBlock01> checkLst){

		// 削除フラグ
		boolean flgDelete = false;

		// 削除ブロック一覧
		int[][] deleteBlocks = new int[BLOCK_ROW_COUNT][BLOCK_COL_COUNT];

		// チェックブロック一覧の件数分、ループ
		for(int i = 0; i < checkLst.size(); i++){

			// チェックブロック取得
			KSpriteBlock01 sprBlock = checkLst.get(i);

			int row = getRow(sprBlock.getY());
			int col = getCol(sprBlock.getX());

			// 既にチェックが終わっている場合、
			if(deleteBlocks[row][col] != CHECK_NO_CHECK){
				// コンティニュー
				continue;
			}

			// 既に削除段階にある場合、
			if(sprBlocks[row][col].getDeleteStage() != -1){
				// コンティニュー
				continue;
			}

			// ブロック色を取得
			int color = sprBlocks[row][col].getColor();

			// 削除候補一覧生成
			ArrayList<int[]> deleteKohoLst	= new ArrayList<int[]>();

			// チェック状況一覧
			int[][] checkedDeletes = new int[BLOCK_ROW_COUNT][BLOCK_COL_COUNT];

			// チェック状況一覧に反映。削除候補とする。
			checkedDeletes[row][col] = CHECK_DELETE;

			// 削除候補一覧に追加
			deleteKohoLst.add(new int[]{row, col});

			// 削除候補一覧の件数分、ループ
			for(int j = 0; j < deleteKohoLst.size(); j++){

				int row0 = deleteKohoLst.get(j)[0];
				int col0 = deleteKohoLst.get(j)[1];

				// 既にチェックが終わっている場合、
				if(deleteBlocks[row0][col0] != CHECK_NO_CHECK){
					// コンティニュー
					continue;
				}

				// 既に削除段階にある場合、
				if(sprBlocks[row0][col0].getDeleteStage() != -1){
					// コンティニュー
					continue;
				}

				// 左

				// 一番左ではない場合、
				if(col0 > 0){

					// 位置情報
					int row1 = row0;
					int col1 = col0 - 1;

					// 未チェック かつ 削除ブロック一覧に登録されていない場合、
					if(checkedDeletes[row1][col1] == CHECK_NO_CHECK && deleteBlocks[row1][col1] == CHECK_NO_CHECK){

						// スプライトブロックが存在しない場合、
						if(sprBlocks[row1][col1] == null){

							// チェック状況一覧に反映。残す。
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						// 既に削除段階にある場合、
						}else if(sprBlocks[row1][col1].getDeleteStage() != -1){

							// チェック状況一覧に反映。残す。
							// （と、いうか、別のところで消える）
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						// 同じ色の場合、
						}else if(sprBlocks[row1][col1].getColor() == color){

							// チェック状況一覧に反映。削除候補にする
							checkedDeletes[row1][col1] = CHECK_DELETE;

							// 削除候補一覧に追加
							deleteKohoLst.add(new int[]{row1, col1});

						// 同じ色でない場合、
						}else{

							// チェック状況一覧に反映。残す。
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						}

					} // end if 未チェックの場合

				} // end if 一番左ではない場合

				// 右

				// 一番右ではない場合、
				if(col0 < BLOCK_COL_COUNT - 1){

					// 位置情報
					int row1 = row0;
					int col1 = col0 + 1;

					// 未チェック かつ 削除ブロック一覧に登録されていない場合、
					if(checkedDeletes[row1][col1] == CHECK_NO_CHECK && deleteBlocks[row1][col1] == CHECK_NO_CHECK){

						// スプライトブロックが存在しない場合、
						if(sprBlocks[row1][col1] == null){

							// チェック状況一覧に反映。残す。
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						// 既に削除段階にある場合、
						}else if(sprBlocks[row1][col1].getDeleteStage() != -1){

							// チェック状況一覧に反映。残す。
							// （と、いうか、別のところで消える）
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						// 同じ色の場合、
						}else if(sprBlocks[row1][col1].getColor() == color){

							// チェック状況一覧に反映。削除候補にする
							checkedDeletes[row1][col1] = CHECK_DELETE;

							// 削除候補一覧に追加
							deleteKohoLst.add(new int[]{row1, col1});

						// 同じ色でない場合、
						}else{

							// チェック状況一覧に反映。残す。
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						}

					} // end if 未チェックの場合

				} // end if 一番右ではない場合

				// 上

				// 一番上ではない場合、
				if(row0 > 0){

					// 位置情報
					int row1 = row0 - 1;
					int col1 = col0;

					// 未チェック かつ 削除ブロック一覧に登録されていない場合、
					if(checkedDeletes[row1][col1] == CHECK_NO_CHECK && deleteBlocks[row1][col1] == CHECK_NO_CHECK){

						// スプライトブロックが存在しない場合、
						if(sprBlocks[row1][col1] == null){

							// チェック状況一覧に反映。残す。
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						// 既に削除段階にある場合、
						}else if(sprBlocks[row1][col1].getDeleteStage() != -1){

							// チェック状況一覧に反映。残す。
							// （と、いうか、別のところで消える）
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						// 同じ色の場合、
						}else if(sprBlocks[row1][col1].getColor() == color){

							// チェック状況一覧に反映。削除候補にする
							checkedDeletes[row1][col1] = CHECK_DELETE;

							// 削除候補一覧に追加
							deleteKohoLst.add(new int[]{row1, col1});

						// 同じ色でない場合、
						}else{

							// チェック状況一覧に反映。残す。
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						}

					} // end if 未チェックの場合

				} // end if 一番上ではない場合

				// 下

				// 一番下ではない場合、
				if(row0 < BLOCK_ROW_COUNT - 1){

					// 位置情報
					int row1 = row0 + 1;
					int col1 = col0;

					// 未チェック かつ 削除ブロック一覧に登録されていない場合、
					if(checkedDeletes[row1][col1] == CHECK_NO_CHECK && deleteBlocks[row1][col1] == CHECK_NO_CHECK){

						// スプライトブロックが存在しない場合、
						if(sprBlocks[row1][col1] == null){

							// チェック状況一覧に反映。残す。
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						// 既に削除段階にある場合、
						}else if(sprBlocks[row1][col1].getDeleteStage() != -1){

							// チェック状況一覧に反映。残す。
							// （と、いうか、別のところで消える）
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						// 同じ色の場合、
						}else if(sprBlocks[row1][col1].getColor() == color){

							// チェック状況一覧に反映。削除候補にする
							checkedDeletes[row1][col1] = CHECK_DELETE;

							// 削除候補一覧に追加
							deleteKohoLst.add(new int[]{row1, col1});

						// 同じ色でない場合、
						}else{

							// チェック状況一覧に反映。残す。
							checkedDeletes[row1][col1] = CHECK_LEAVE;

						}

					} // end if 未チェックの場合

				} // end if 一番下ではない場合

			} // end for 削除候補一覧の件数分、ループ

			// 削除候補一覧が３以上の場合、
			if(deleteKohoLst.size() >= 3){

				// 星の場合、
				if(color == STAGE_STAR){

					// 星の数が最大ではない場合、
					if(countStar < COUNT_STAR){

						// 星を表示
						panel.addSprite(LAYOUT_SENTAKU, sprBrockStars[countStar]);

						// 星の数を追加
						countStar++;

					}

				// レインボーの場合、
				}else if(color == STAGE_RAINBOW){

					// レインボーの数が最大ではない場合、
					if(countRainbow < COUNT_RAINBOW){

						// レインボーを表示
						panel.addSprite(LAYOUT_SENTAKU, sprBrockRainbows[countRainbow]);

						// レインボーの数を追加
						countRainbow++;

					}

/*
					//
					// 全消し
					//

					// 削除スプライトブロック一覧を生成
					ArrayList<KSpriteBlock01> deleteSprBlockLst	= new ArrayList<KSpriteBlock01>();

					// 行ループ
					for(row = 0; row < BLOCK_ROW_COUNT; row++){

						// 列ループ
						for(col = 0; col < BLOCK_COL_COUNT; col++){

							// スプライトブロックを取得
							sprBlock = sprBlocks[row][col];

							// スプライトブロックが存在しない場合、
							// （いない場合がある）
							if(sprBlock == null){
								// コンティニュー
								continue;
							}

							// 既に削除段階にある場合、
							if(sprBlock.getDeleteStage() != -1){
								// コンティニュー
								continue;
							}

							// 削除スプライトブロック一覧に追加
							deleteSprBlockLst.add(sprBlock);

						} // end for 列ループ

					} // end for 行ループ

					// 削除スプライトブロック一覧をリターン
					return deleteSprBlockLst;
*/
				} // end if レインボーの場合

				// 削除フラグを削除ありにする
				flgDelete = true;

				// 削除候補一覧の件数分、ループ
				for(int j = 0; j < deleteKohoLst.size(); j++){

					// 削除候補を取得
					row = deleteKohoLst.get(j)[0];
					col = deleteKohoLst.get(j)[1];

					// 削除ブロック一覧に削除を設定
					deleteBlocks[row][col] = CHECK_DELETE;

				} // end for 削除候補一覧の件数分、ループ

			} // end if 削除候補一覧が３以上の場合

		} // end for チェックブロック一覧の件数分、ループ

		// 削除ありの場合、
		if(flgDelete){

			// 削除スプライトブロック一覧を生成
			ArrayList<KSpriteBlock01> deleteSprBlockLst	= new ArrayList<KSpriteBlock01>();

			// 行ループ
			for(int row = 0; row < BLOCK_ROW_COUNT; row++){

				// 列 ループ
				for(int col = 0; col < BLOCK_COL_COUNT; col++){

					// 削除の場合、
					if(deleteBlocks[row][col] == CHECK_DELETE){

						// スプライトブロックを取得
						KSpriteBlock01 sprBlock = sprBlocks[row][col];

						// 削除スプライトブロック一覧に追加
						deleteSprBlockLst.add(sprBlock);

						// 削除段階を設定
						sprBlock.setDeleteStage(0);

					} // end if 削除の場合

				} // end for 列ループ

			} // end for 行ループ

			// 削除スプライトブロック一覧をリターン
			return deleteSprBlockLst;

		} // end if 削除ありの場合、

		// nullでリターン
		return null;

	} // end check

	/**
	 * パネル取得.
	 * @return KPanel パネル
	 */
	public KPanel getKPanel(){

		// パネルをリターン
		return this.panel;

	}

	/**
	 * マウスイベント.
	 * <pre>
	 * マウスイベントによる制御を行います。
	 * </pre>
	 * @param me マウスイベント
	 */
	synchronized public void mouseEvent(MouseEvent me){

		// フェーズ分け
		switch(this.phase){

			// タイトル画面フェーズ
			case PHASE_TITLE:

				// クリック以外、
				if(me.getID() != MouseEvent.MOUSE_CLICKED){
					// リターン
					return;
				}

				// 音楽をストップ
				midiTitle.stop();

				// 時間を初期化
				time = 0;

				// ステージ開始フェーズへ
				phase = PHASE_STAGE_START;

				break;

			// 通常フェーズ
			case PHASE_RUN:

				// 押した／ドラッグ／離した以外
				if(me.getID() != MouseEvent.MOUSE_PRESSED && me.getID() != MouseEvent.MOUSE_DRAGGED &&
								me.getID() != MouseEvent.MOUSE_RELEASED){
					// リターン
					return;
				}

				// 押した時、
				if(me.getID() == MouseEvent.MOUSE_PRESSED){

					// 左ボタン以外の場合、
					if(me.getButton() != MouseEvent.BUTTON1){
						// リターン
						return;
					}

					// 選んでいるブロック位置を初期化
					this.selectRow0 = -1;
					this.selectCol0 = -1;

					// 場所取得
					int y = me.getY();
					int x = me.getX();

					// ブロック位置取得
					int row = getRow(y);
					int col = getCol(x);

					// ブロックの場所以外の場合 かつ アイテム行以外の場合、
					if((row < 0 || row >= BLOCK_ROW_COUNT ||
									col < 0 || col >= BLOCK_COL_COUNT) &&
									row != BLOCK_ROW_COUNT){
						// リターン
						return;
					}

					// 選んでいるブロック位置を保存
					this.selectRow0 = row;
					this.selectCol0 = col;

					// 選んでいるマウス位置を保存
					this.y0 = y;
					this.x0 = x;

				// ドラッグした時、
				}else if(me.getID() == MouseEvent.MOUSE_DRAGGED){

					// 押したのがアイテム行の場合、
					if(selectRow0 == BLOCK_ROW_COUNT){
						// リターン
						return;
					}

					// ブロック位置を初期化
					this.selectRow1 = -1;
					this.selectCol1 = -1;

					// 囲みを一旦解除
					panel.removeSprite(LAYOUT_SENTAKU, sprKakomuY);
					panel.removeSprite(LAYOUT_SENTAKU, sprKakomuX);

					// ブロック位置を保存していない場合、
					if(this.selectRow0 == -1){
						// リターン
						return;
					}

					// 場所取得
					int y = me.getY();
					int x = me.getX();

					// ブロック位置取得
					int row = getRow(y);
					int col = getCol(x);

					// 移動量（絶対値）を計算
					int amountX = Math.abs(this.x0 - x);
					int amountY = Math.abs(this.y0 - y);

					// X方向へ移動
					if(amountX >= amountY){

						// 選んでいるブロック位置と一緒の場合、
						if(this.selectCol0 == col){
							// リターン
							return;
						}

						// 左方向の場合、
						if(this.selectCol0 > col){

							// 選んでいるブロック位置が一番左の場合、
							if(this.selectCol0 == 0){
								// リターン
								return;
							}

							// 囲む
							sprKakomuX.setY(getYSprBlock(this.selectRow0));
							sprKakomuX.setX(getXSprBlock(this.selectCol0 - 1));
							panel.addSprite(LAYOUT_SENTAKU, sprKakomuX);

							// ブロック位置取得
							this.selectRow1 = this.selectRow0;
							this.selectCol1 = this.selectCol0 - 1;

						// 右方向の場合、
						}else{

							// 選んでいるブロック位置が一番右の場合、
							if(this.selectCol0 >= BLOCK_COL_COUNT - 1){
								// リターン
								return;
							}

							// 囲む
							sprKakomuX.setY(getYSprBlock(this.selectRow0));
							sprKakomuX.setX(getXSprBlock(this.selectCol0));
							panel.addSprite(LAYOUT_SENTAKU, sprKakomuX);

							// ブロック位置取得
							this.selectRow1 = this.selectRow0;
							this.selectCol1 = this.selectCol0 + 1;

						} // end if 右方向の場合

					// Y方向へ移動
					}else{

						// 選んでいるブロック位置と一緒の場合、
						if(this.selectRow0 == row){
							// リターン
							return;
						}

						// 上方向の場合、
						if(this.selectRow0 > row){

							// 選んでいるブロック位置が一番上の場合、
							if(this.selectRow0 == 0){
								// リターン
								return;
							}

							// 囲む
							sprKakomuY.setY(getYSprBlock(this.selectRow0 - 1));
							sprKakomuY.setX(getXSprBlock(this.selectCol0));
							panel.addSprite(LAYOUT_SENTAKU, sprKakomuY);

							// ブロック位置取得
							this.selectRow1 = this.selectRow0 - 1;
							this.selectCol1 = this.selectCol0;

						// 下方向の場合、
						}else{

							// 選んでいるブロック位置が一番下の場合、
							if(this.selectRow0 >= BLOCK_ROW_COUNT - 1){
								// リターン
								return;
							}

							// 囲む
							sprKakomuY.setY(getYSprBlock(this.selectRow0));
							sprKakomuY.setX(getXSprBlock(this.selectCol0));
							panel.addSprite(LAYOUT_SENTAKU, sprKakomuY);

							// ブロック位置取得
							this.selectRow1 = this.selectRow0 + 1;
							this.selectCol1 = this.selectCol0;

						} // end if 下方向の場合

					} // end if Y方向へ移動

				// 離した時、
				}else if(me.getID() == MouseEvent.MOUSE_RELEASED){

					// 左ボタン以外の場合、
					if(me.getButton() != MouseEvent.BUTTON1){
						// リターン
						return;
					}

					// 囲みを解除
					panel.removeSprite(LAYOUT_SENTAKU, sprKakomuY);
					panel.removeSprite(LAYOUT_SENTAKU, sprKakomuX);

					// 押したのがアイテム行の場合、
					if(selectRow0 == BLOCK_ROW_COUNT){

						// 場所取得
						int y = me.getY();
						int x = me.getX();

						// ブロック位置取得
						int row = getRow(y);
						int col = getCol(x);

						// 押したのと離した行列が一緒の場合
						if(selectRow0 == row && selectCol0 == col){

							// アイテムチェック
							checkItem(col);

						}

						// ブロック位置を初期化
						this.selectRow0 = -1;
						this.selectCol0 = -1;
						this.selectRow1 = -1;
						this.selectCol1 = -1;

						// リターン
						return;
					}

					// ブロック位置を保存していない場合、
					if(this.selectRow0 == -1 || this.selectRow1 == -1){

						// ブロック位置を初期化
						this.selectRow0 = -1;
						this.selectCol0 = -1;
						this.selectRow1 = -1;
						this.selectCol1 = -1;

						// リターン
						return;
					}

					// 選んでいるブロック位置と一緒の場合、
					if(this.selectRow0 == this.selectRow1 && this.selectCol0 == this.selectCol1){

						// ブロック位置を初期化
						this.selectRow0 = -1;
						this.selectCol0 = -1;
						this.selectRow1 = -1;
						this.selectCol1 = -1;

						// リターン
						return;
					}

					// スプライトブロックを取得
					KSpriteBlock01 sprBlock0 = sprBlocks[selectRow0][selectCol0];
					KSpriteBlock01 sprBlock1 = sprBlocks[selectRow1][selectCol1];

					// スプライトブロックが存在しない場合、
					if(sprBlock0 == null || sprBlock1 == null){
						// リターン
						return;
					}

					// すでに削除中の場合、
					// もう一度消すと、おかしくなる
					if(sprBlock0.getDeleteStage() != -1 || sprBlock1.getDeleteStage() != -1){
						// リターン
						return;
					}

					// すでにチェックブロック一覧に含まれている場合、
					if(this.checkLst.contains(sprBlock0) || this.checkLst.contains(sprBlock1)){
						// リターン
						// 落下中のブロック側でチェック
						return;
					}

					// チェックブロック一覧を生成
					ArrayList<KSpriteBlock01> checkLst = new ArrayList<KSpriteBlock01>();

					// チェックブロック一覧に設定
					checkLst.add(sprBlock0);
					checkLst.add(sprBlock1);

					// ブロックの配置を変える
					blockChange(this.selectRow0, this.selectCol0, this.selectRow1, this.selectCol1);

					// 効果音をスタート
					waveClick.start();

					// チェック
					ArrayList<KSpriteBlock01> deleteSprBlockLst = check(checkLst);

					// 削除一覧が返却されてきた場合、
					if(deleteSprBlockLst != null){

						// 時間一覧に追加
						timeLst.add("0");

						// 削除スプライトブロック一覧一覧に追加
						deleteSprBlockLstLst.add(deleteSprBlockLst);

					// 削除一覧が返却されてこない場合、
					}else{

						// ブロックを元に戻す
						blockChange(this.selectRow0, this.selectCol0, this.selectRow1, this.selectCol1);

					} // end if 削除一覧が返却されてこない場合

					// ブロック位置を初期化
					this.selectRow0 = -1;
					this.selectCol0 = -1;
					this.selectRow1 = -1;
					this.selectCol1 = -1;

				} // end if

				break;

			default:
				break;

		} // end switch フェーズ分け

	} // end mouseEvent

	/**
	 * ブロック初期化.
	 */
	private void initBlocks(){

		// 行ループ
		for(int row = 0; row < BLOCK_ROW_COUNT; row++){

			// 列ループ
			for(int col = 0; col < BLOCK_COL_COUNT; col++){

				// スプライトブロックを生成
				KSpriteBlock01 sprBlock =  new KSpriteBlock01(panel, getNewBlock());

				// スプライトブロック一覧に設定
				sprBlocks[row][col] = sprBlock;

				// ブロック位置設定
				sprBlock.setY(POS_Y + row * 32);
				sprBlock.setX(POS_X + col * 32);

				// パネルにブロックを追加
				panel.addSprite(LAYOUT_BLK0, sprBlock);

			} // end for 列ループ

		} // end for 行ループ

	} // end initBlocks

	/**
	 * 新しいブロック色を取得.
	 * <pre>
	 * ステージを考慮したブロック色を返します。
	 * </pre>
	 * @return int 新しいブロック色
	 */
	private int getNewBlock(){

		int color = (stage - 1) / 2 + 4;
		color = (color > 11)?11: color;

		return (int)(Math.random() * color);

	}

	/**
	 * スコア加算.
	 * <pre>
	 * スコア加算する場合は、呼び出してください。
	 * </pre>
	 * @param scoreAdd 追加する点数
	 */
	public void addScore(int scoreAdd){

		// スコアを加算
		this.score = this.score + scoreAdd;

		// スコアを表示
		kTextScore.setText("SCORE : " + Integer.toString(score));

		// スコアを設定
		sprScore.setScore(this.score);

		// ハイスコアが更新された場合、
		if(this.score > this.scoreHigh){
		
			// ハイスコアを置き換え
			this.scoreHigh = this.score;

			// ハイスコアを表示
			kTextScoreHigh.setText("HIGH-SCORE : " + Integer.toString(scoreHigh));

		} // end if ハイスコアが更新された場合

		// ステージを進める場合、
		if(score > stage * 10000){

			// 制限時間を初期化
			limit = LIMIT_INIT;

			// ステージを進める
			stage++;

			// ステージを表示
			kTextStage.setText("STAGE : " + Integer.toString(stage));

			// クリアブロックにステージクリアを伝える
			sprBlockScore.clearStage();

			// Hurryupが演奏中の場合、
			if(midiHurryup.isRunning()){

				// 音楽をストップ
				midiHurryup.stop();
				// 演奏位置初期化
				midiGame.init();
				// 音楽をスタート
				midiGame.start();
				// 時間ブロックに設定
				sprBlockLimit.setHurryup(false);

			}

			// ステージが３の場合、
			if(stage == 3){

				// 背景を変更する
				spriteBackground.setImage(1);

				// テキストの色を変更
				kTextScoreHigh.setForeground(Color.black);
				kTextScore.setForeground(Color.black);
				kTextStage.setForeground(Color.black);
				kTextLimit.setForeground(Color.black);
				kTextMessage.setForeground(Color.black);
				sprBlockLimit.setForeground(new Color(192, 192, 255));

			// ステージが５の場合、
			}else if(stage == 5){

				// 背景を変更する
				spriteBackground.setImage(2);

				// テキストの色を変更
				kTextScoreHigh.setForeground(Color.white);
				kTextScore.setForeground(Color.white);
				kTextStage.setForeground(Color.white);
				kTextLimit.setForeground(Color.white);
				kTextMessage.setForeground(Color.white);
				sprBlockLimit.setForeground(Color.white);

			} // end if ステージが５の場合

			// 100万点単位の場合、
			if((score / 10000) % 100 == 0){

				// 効果音をスタート
				wave100man.start();

			// 10万点単位の場合、
			}else if((score / 10000) % 10 == 0){

				// 効果音をスタート
				wave10man.start();

			// 他の点数の場合、
			}else{

				// 効果音をスタート
				waveRoundup.start();

			} // end if

		} // end ifステージを進める場合

	} // end addScore

	/**
	 * 行位置取得.
	 * <pre>
	 * パネル上の位置Yから行位置を取得します。
	 * ブロック位置ではなくても、仮想的な位置を返します。
	 * </pre>
	 * @param y 位置Y
	 * @return int 行位置
	 */
	private int getRow(int y){

		// 行位置をリターン
		return (y - POS_Y) / 32;

	} // end getRow

	/**
	 * 列位置取得.
	 * <pre>
	 * パネル上の位置Xから列位置を取得します。
	 * ブロック位置ではなくても、仮想的な位置を返します。
	 * </pre>
	 * @param x 位置X
	 * @return int 列位置
	 */
	private int getCol(int x){

		// 列位置をリターン
		if(x < 32){
			return -1;
		}
		return (x - POS_X) / 32;

	} // end getCol

	/**
	 * スプライトブロック位置Y取得.
	 * <pre>
	 * 行位置からパネル上の位置Yを取得します。
	 * </pre>
	 * @param row 行位置
	 * @return int 位置Y
	 */
	private int getYSprBlock(int row){

		// ブロック位置をリターン
		return POS_Y + row * 32;

	} // end getYSprBlock

	/**
	 * スプライトブロック位置X取得.
	 * <pre>
	 * 列位置からパネル上の位置Xを取得します。
	 * </pre>
	 * @param col 列位置
	 * @return int 位置X
	 */
	private int getXSprBlock(int col){

		// ブロック位置をリターン
		return POS_X + col * 32;

	} // end getXSprBlock

	/**
	 * ブロック入れ替え.
	 */
	private void blockChange(int row0, int col0, int row1, int col1){

		// スプライト位置を変更
		KSpriteBlock01 sprBlock = sprBlocks[row0][col0];
		sprBlocks[row0][col0] = sprBlocks[row1][col1];
		sprBlocks[row1][col1] = sprBlock;

		// スプライト座標を変更
		int x = sprBlocks[row0][col0].getX();
		sprBlocks[row0][col0].setX(sprBlocks[row1][col1].getX());
		sprBlocks[row1][col1].setX(x);

		int y = sprBlocks[row0][col0].getY();
		sprBlocks[row0][col0].setY(sprBlocks[row1][col1].getY());
		sprBlocks[row1][col1].setY(y);

	} // end blockChange

	/**
	 * アイテムチェック.
	 * @param col 列
	 */
	private void checkItem(int col){

		// 列を補正
		col++;

		// 列が星の場合、
		if(col < COUNT_STAR){

			// 星が存在する場合、
			if(col < countStar){

				// 星を減らす
				countStar--;

				// スプライトを削除
				sprBrockStars[countStar].removeSprite();

				// 星生成
				sprStar = new KSpriteStar(panel);

				// 星を表示
				panel.addSprite(LAYOUT_SENTAKU, sprStar);

				// 30％の確率で
				if(Math.random() < 0.3f){

					// 女の子生成
					sprGirl = new KSpriteGirl(panel);

					// 女の子を表示
					panel.addSprite(LAYOUT_SENTAKU, sprGirl);

				}

				// 効果音をスタート
				waveStar.start();

				// 削除スプライトブロック一覧を生成
				ArrayList<KSpriteBlock01> deleteSprBlockLst	= new ArrayList<KSpriteBlock01>();

				// 行ループ
				for(int row = 0; row < BLOCK_ROW_COUNT; row++){

					// 列ループ
					for(col = 14 - row * 2; col < 22 - row * 2; col++){

						// 削除できない場合、
						if(col < 0 || col >= BLOCK_COL_COUNT){
							// コンティニュー
							continue;
						}

						// スプライトブロックを取得
						KSpriteBlock01 sprBlock = sprBlocks[row][col];

						// スプライトブロックが存在しない場合、
						// （いない場合がある）
						if(sprBlock == null){
							// コンティニュー
							continue;
						}

						// 既に削除段階にある場合、
						if(sprBlock.getDeleteStage() != -1){
							// コンティニュー
							continue;
						}

						// 削除段階を設定
						sprBlock.setDeleteStage(0);

						// 削除スプライトブロック一覧に追加
						deleteSprBlockLst.add(sprBlock);

					} // end for 列ループ

				} // end for 行ループ

				// 削除時間一覧に追加
				timeLst.add("0");

				// 削除スプライトブロック一覧一覧に追加
				deleteSprBlockLstLst.add(deleteSprBlockLst);

			} // end if 星が存在する場合

		// 列がレインボーの場合、
		}else if(col < COUNT_STAR + COUNT_RAINBOW){

			// 列を補正
			col = col - COUNT_STAR;

			// レインボーが存在する場合、
			if(col < countRainbow){

				// レインボーを減らす
				countRainbow--;

				// スプライトを削除
				sprBrockRainbows[countRainbow].removeSprite();

				// レインボー生成
				sprRainbow = new KSpriteRainbow(panel);

				// レインボーを表示
				panel.addSprite(LAYOUT_SENTAKU, sprRainbow);

				// 効果音をスタート
				waveRainbow.start();

				// 削除スプライトブロック一覧を生成
				ArrayList<KSpriteBlock01> deleteSprBlockLst	= new ArrayList<KSpriteBlock01>();

				// 行ループ
				for(int row = 0; row < BLOCK_ROW_COUNT; row++){

					// 列ループ
					for(col = 0; col < BLOCK_COL_COUNT; col++){

						// スプライトブロックを取得
						KSpriteBlock01 sprBlock = sprBlocks[row][col];

						// スプライトブロックが存在しない場合、
						// （いない場合がある）
						if(sprBlock == null){
							// コンティニュー
							continue;
						}

						// 既に削除段階にある場合、
						if(sprBlock.getDeleteStage() != -1){
							// コンティニュー
							continue;
						}

						// 削除段階を設定
						sprBlock.setDeleteStage(0);

						// 削除スプライトブロック一覧に追加
						deleteSprBlockLst.add(sprBlock);

					} // end for 列ループ

				} // end for 行ループ

				// 削除時間一覧に追加
				timeLst.add("0");

				// 削除スプライトブロック一覧一覧に追加
				deleteSprBlockLstLst.add(deleteSprBlockLst);

			} // end if レインボーが存在する場合

		} // end if 列がレインボーの場合

	} // end checkItem

	/**
	 * マウスイベント.
	 */
	private class KCPMouseAdapter extends MouseAdapter {

		/**
		 * マウスクリック.
		 */
		public void mouseClicked(MouseEvent me){

			// スーパークラス呼び出し
			super.mouseClicked(me);

			// マウスイベント呼び出し
			KCtrlPZL.this.mouseEvent(me);

		} // end mouseClicked

		/**
		 * マウス押された.
		 */
		public void mousePressed(MouseEvent me){

			// スーパークラス呼び出し
//			super.mousePressed(me);

			// マウスイベント呼び出し
			KCtrlPZL.this.mouseEvent(me);

		} // end mousePressed

		/**
		 * マウス離された.
		 */
		public void mouseReleased(MouseEvent me){

			// スーパークラス呼び出し
//			super.mouseReleased(me);

			// マウスイベント呼び出し
			KCtrlPZL.this.mouseEvent(me);

		} // end mouseReleased

		/**
		 * ドラッグされた.
		 */
		public void mouseDragged(MouseEvent me){

			// スーパークラス呼び出し
//			super.mouseDragged(me);

			// マウスイベント呼び出し
			KCtrlPZL.this.mouseEvent(me);

		} // end mouseDragged

	} // end KCPMouseAdapter

}
