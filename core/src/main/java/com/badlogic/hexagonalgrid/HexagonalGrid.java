package com.badlogic.hexagonalgrid;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileSet;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.HexagonalTiledMapRenderer;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.math.Vector3;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class HexagonalGrid extends ApplicationAdapter implements InputProcessor {
    private TiledMap tiledMap;
    private HexagonalTiledMapRenderer renderer;
    private OrthographicCamera camera;
    private float hexWidth = 64;
    private float hexHeight = 55;
    private SpriteBatch batch;
    private BitmapFont font;
    private Texture warlock;

    @Override
    public void create() {
        // Create and configure the camera
        camera = new OrthographicCamera();
        camera.setToOrtho(false, Gdx.graphics.getWidth() * 2, Gdx.graphics.getHeight() * 2);
        camera.update();

        // Load the TMX file and renderer
        tiledMap = new TmxMapLoader().load("HexagonalGrid.tmx");

        TiledMapTileLayer layer = (TiledMapTileLayer) tiledMap.getLayers().get("Tile Layer 1");

        for (int x = 0; x < layer.getWidth(); x++) {
            for (int y = 0; y < layer.getHeight(); y++) {
                TiledMapTileLayer.Cell cell = layer.getCell(x, y);

                if (cell == null || cell.getTile() == null) {
                    System.out.println("Tile at (" + x + ", " + y + ") is EMPTY");
                } else {
                    int tileID = cell.getTile().getId();
                    System.out.println("Tile at (" + x + ", " + y + ") has TileID: " + tileID);
                }
            }
        }

        renderer = new HexagonalTiledMapRenderer(tiledMap);

        batch = new SpriteBatch();
        font = new BitmapFont();
        warlock = new Texture("warlock.png");


        Gdx.input.setInputProcessor(this);
    }

    @Override
    public void render() {
        // Clear the screen
        Gdx.gl.glClearColor(0.75f, 0.85f, 0.65f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Update the camera
        camera.update();

        // Render the map
        renderer.setView(camera);
        renderer.render();

        batch.begin();
        batch.draw(warlock,10,20);

        batch.end();
    }


    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        // Convert screen coordinates to world coordinates
        Vector3 worldCoords = camera.unproject(new Vector3(screenX, screenY, 0));
        float worldX = worldCoords.x;
        float worldY = worldCoords.y;

        // Calculate approximate column and row
        float col = worldCoords.x / (hexWidth * 0.75f);
        float row = worldCoords.y / hexHeight;

        // Convert to integer tile indices
        int tileX = (int) col;
        int tileY = (int) row;

        // Adjust for staggered columns (flat-top hex grids stagger in Y direction)
        if (tileX % 2 == 1) {
            tileY = (int) ((worldCoords.y - (hexHeight / 2)) / hexHeight);
        }

        System.out.println("Clicked hex tile at: (" + tileX + ", " + tileY + ")");

        return true;
    }

    @Override
    public void dispose() {
        tiledMap.dispose();
        renderer.dispose();
        batch.dispose();
        font.dispose();
    }

    @Override public boolean keyDown(int keycode) { return false; }
    @Override public boolean keyUp(int keycode) { return false; }
    @Override public boolean keyTyped(char character) { return false; }
    @Override public boolean touchUp(int screenX, int screenY, int pointer, int button) { return false; }
    @Override public boolean touchDragged(int screenX, int screenY, int pointer) { return false; }
    @Override public boolean touchCancelled(int screenX, int screenY, int pointer, int button) { return false; }
    @Override public boolean mouseMoved(int screenX, int screenY) { return false; }
    @Override public boolean scrolled(float amountX, float amountY) { return false; }
}
