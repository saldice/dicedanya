public DicedanyaBodyLayer(
    RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent,
    EntityModelSet modelSet
) {
    super(parent);

    this.bodyModel = new DicedanyaBodyModel(
        modelSet.bakeLayer(DicedanyaBodyModel.LAYER_LOCATION)
    );
}
