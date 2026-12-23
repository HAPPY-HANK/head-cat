package headcat;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public class CatModel extends EntityModel<AvatarRenderState> {
    private final ModelPart body, head, leftEar, rightEar, tail, leftLid, rightLid;

    public CatModel(ModelPart root) {
        super(root);
        body = root.getChild("body");
        head = root.getChild("head");
        leftEar = head.getChild("left_ear");
        rightEar = head.getChild("right_ear");
        leftLid = head.getChild("left_lid");
        rightLid = head.getChild("right_lid");
        tail = root.getChild("tail");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        // y is negative going up; the top of the player's head is about -8.5
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-3, -4, -4, 6, 4, 8), PartPose.offset(0, -8.5F, 1));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(28, 0)
                .addBox(-3, -3.5F, -3, 6, 5, 4), PartPose.offset(0, -11, -4));
        head.addOrReplaceChild("left_ear", CubeListBuilder.create().texOffs(48, 0)
                .addBox(-1, -2, -0.5F, 2, 2, 1), PartPose.offset(2, -3.5F, -1));
        head.addOrReplaceChild("right_ear", CubeListBuilder.create().texOffs(48, 0)
                .addBox(-1, -2, -0.5F, 2, 2, 1), PartPose.offset(-2, -3.5F, -1));
        head.addOrReplaceChild("left_lid", CubeListBuilder.create().texOffs(48, 4)
                .addBox(1, -2.5F, -3.05F, 1, 2, 0), PartPose.ZERO);
        head.addOrReplaceChild("right_lid", CubeListBuilder.create().texOffs(48, 4)
                .addBox(-2, -2.5F, -3.05F, 1, 2, 0), PartPose.ZERO);
        root.addOrReplaceChild("left_paw", CubeListBuilder.create().texOffs(0, 12)
                .addBox(1, -1.5F, -2, 2, 2, 3), PartPose.offset(0, -8.5F, -5));
        root.addOrReplaceChild("right_paw", CubeListBuilder.create().texOffs(0, 12)
                .addBox(-3, -1.5F, -2, 2, 2, 3), PartPose.offset(0, -8.5F, -5));
        root.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(16, 12)
                .addBox(-0.5F, -0.5F, 0, 1, 1, 7), PartPose.offset(0, -11, 5));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(AvatarRenderState state) {
        super.setupAnim(state); // resets the pose each frame
        float t = state.ageInTicks; // 20 ticks = 1 second

        // tail swishes, faster while you walk
        float walk = Math.min(state.walkAnimationSpeed, 1);
        tail.yRot = (float) Math.sin(t * 0.12F) * 0.5F
                + (float) Math.sin(state.walkAnimationPos * 0.6F) * 0.4F * walk;
        tail.xRot = 0.7F + (float) Math.sin(t * 0.07F) * 0.15F;

        // breathing
        body.yScale = 1 + (float) Math.sin(t * 0.1F) * 0.03F;

        // looks around slowly
        head.yRot = (float) Math.sin(t * 0.025F) * 0.45F;
        head.zRot = (float) Math.sin(t * 0.017F) * 0.12F;

        // ear twitch every 4.5 seconds
        float twitch = t % 90;
        if (twitch < 6) leftEar.zRot = (float) Math.sin(twitch * Math.PI / 3) * 0.3F;

        // blink every 3.5 seconds
        boolean blink = t % 70 < 3;
        leftLid.visible = blink;
        rightLid.visible = blink;
    }
}
