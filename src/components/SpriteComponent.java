package components;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class SpriteComponent implements IComponent {
    public BufferedImage current;

    // idle
    public BufferedImage front, back, left, right;

    // walk
    public BufferedImage frontRightLeg, frontLeftLeg;
    public BufferedImage backRightLeg, backLeftLeg;
    public BufferedImage rightRightLeg, rightLeftLeg;
    public BufferedImage leftRightLeg, leftLeftLeg;

    public LeadingLeg leadingLeg;
    public int spriteCounter = 0;

    public SpriteComponent(BufferedImage front, BufferedImage back, BufferedImage left, BufferedImage right,
                           BufferedImage frontRightLeg, BufferedImage frontLeftLeg,
                           BufferedImage backRightLeg, BufferedImage backLeftLeg,
                           BufferedImage rightRightLeg, BufferedImage rightLeftLeg,
                           BufferedImage leftRightLeg, BufferedImage leftLeftLeg
    ) {
        this.front = front; this.back = back; this.left = left; this.right = right;
        this.frontRightLeg = frontRightLeg; this.frontLeftLeg = frontLeftLeg;
        this.backRightLeg = backRightLeg; this.backLeftLeg = backLeftLeg;
        this.rightRightLeg = rightRightLeg; this.rightLeftLeg = rightLeftLeg;
        this.leftRightLeg = leftRightLeg; this.leftLeftLeg = leftLeftLeg;
        this.current = front;
    };

    public static SpriteComponent loadPlayerSprites() {
            try {
                BufferedImage playerFront = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_r.png"));
                BufferedImage playerFrontRightLeg = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_front_rl_r.png"));
                BufferedImage playerFrontLeftLeg = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_front_ll_r.png"));
                BufferedImage playerBack = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_back_r.png"));
                BufferedImage playerBackRightLeg = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_back_rl_r.png"));
                BufferedImage playerBackLeftLeg = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_back_ll_r.png"));
                BufferedImage playerRight = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_right_r.png"));
                BufferedImage playerRightRightLeg = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_right_rl_r.png"));
                BufferedImage playerRightLeftLeg = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_right_ll_r.png"));
                BufferedImage playerLeft = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_left_r.png"));
                BufferedImage playerLeftRightLeg = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_left_rl_r.png"));
                BufferedImage playerLeftLeftLeg = ImageIO.read(SpriteComponent.class.getResourceAsStream("/mouse/m2_left_ll_r.png"));

                return new SpriteComponent(playerFront, playerBack, playerLeft, playerRight,
                        playerFrontRightLeg, playerFrontLeftLeg,
                        playerBackRightLeg, playerBackLeftLeg,
                        playerRightRightLeg, playerRightLeftLeg,
                        playerLeftRightLeg, playerLeftLeftLeg
                );
            } catch (IOException e) {
                System.out.println(e);
            }
            throw  new IllegalArgumentException();
    }
}

