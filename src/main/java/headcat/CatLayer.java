package headcat;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

public class CatLayer extends RenderLayer<AvatarRenderState, PlayerModel> {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath("headcat", "textures/cat.png");
    private final CatModel cat = new CatModel(CatModel.createLayer().bakeRoot());

    public CatLayer(RenderLayerParent<AvatarRenderState, PlayerModel> parent) {
        super(parent);
    }

    @Override
    public void submit(PoseStack poses, SubmitNodeCollector collector, int light,
                       AvatarRenderState state, float yRot, float xRot) {
        var me = Minecraft.getInstance().player;
        if (me == null || state.id != me.getId() || state.isInvisible) return;

        poses.pushPose();
        getParentModel().head.translateAndRotate(poses); // cat follows your head
        renderColoredCutoutModel(cat, TEXTURE, poses, collector, light, state, -1, 1);
        poses.popPose();
    }
}
