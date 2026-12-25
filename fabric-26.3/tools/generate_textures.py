from PIL import Image, ImageDraw
from pathlib import Path

OUT = Path(__file__).resolve().parents[1] / "src/main/resources/assets/jennyai/textures/entity"
OUT.mkdir(parents=True, exist_ok=True)

PALETTES = {
    "jenny_winter": ((74, 120, 194), (233, 243, 255), (31, 53, 102)),
    "jenny_beach": ((32, 158, 168), (250, 203, 121), (15, 88, 104)),
    "jenny_boss": ((43, 46, 60), (181, 42, 59), (18, 19, 30)),
    "jenny_lingerie": ((109, 39, 84), (229, 128, 169), (51, 17, 44)),
}
REGIONS = {
    "jenny_winter": (0, 128, 64, 192),
    "jenny_beach": (64, 128, 128, 192),
    "jenny_boss": (128, 128, 192, 192),
    "jenny_lingerie": (192, 128, 256, 192),
}

def gradient(draw, box, top, bottom):
    x0, y0, x1, y1 = box
    for y in range(y0, y1):
        t = (y - y0) / max(1, y1 - y0 - 1)
        color = tuple(int(top[i] * (1 - t) + bottom[i] * t) for i in range(3)) + (255,)
        draw.line((x0, y, x1 - 1, y), fill=color)

def build(name, outfit):
    im = Image.new("RGBA", (256, 256), (0, 0, 0, 0))
    d = ImageDraw.Draw(im, "RGBA")
    skin_top = (255, 224, 198)
    skin_bottom = (214, 151, 126)

    # Face, skin, hair and base body tiles are identical across outfit variants.
    gradient(d, (0, 0, 64, 64), skin_top, skin_bottom)
    d.ellipse((9, 18, 55, 61), fill=(248, 204, 176, 255))
    d.polygon([(8, 26), (13, 7), (27, 2), (47, 7), (58, 25), (54, 31),
               (49, 16), (18, 15), (13, 34)], fill=(205, 103, 48, 255))
    d.ellipse((18, 33, 25, 40), fill=(83, 49, 42, 255))
    d.ellipse((40, 33, 47, 40), fill=(83, 49, 42, 255))
    d.arc((17, 31, 27, 42), 190, 345, fill=(255, 255, 255, 255), width=2)
    d.arc((39, 31, 49, 42), 190, 345, fill=(255, 255, 255, 255), width=2)
    d.arc((25, 43, 41, 54), 10, 170, fill=(156, 65, 75, 255), width=2)
    d.ellipse((29, 41, 35, 44), fill=(231, 144, 131, 150))

    gradient(d, (64, 0, 128, 64), (247, 166, 83), (164, 72, 37))
    for x in [68, 79, 91, 104, 116]:
        d.line((x, 3, x - 5, 60), fill=(255, 204, 129, 160), width=3)

    gradient(d, (0, 64, 64, 128), skin_top, skin_bottom)
    gradient(d, (64, 64, 128, 128), skin_top, skin_bottom)
    gradient(d, (128, 64, 192, 128), skin_top, skin_bottom)
    gradient(d, (192, 64, 256, 128), skin_top, skin_bottom)

    # Only the selected clothing layer is opaque; other model layers stay hidden.
    box = REGIONS[name]
    top, accent, dark = outfit
    gradient(d, box, top, dark)
    x0, y0, x1, y1 = box
    d.line((x0 + 5, y0 + 9, x1 - 5, y0 + 9), fill=(255, 255, 255, 170), width=3)
    d.line((x0 + 7, y0 + 25, x1 - 7, y0 + 25), fill=accent + (220,), width=2)
    d.line((x0 + 7, y0 + 45, x1 - 7, y0 + 45), fill=(255, 255, 255, 90), width=1)

    if name == "jenny_winter":
        d.rectangle((x0 + 4, y0 + 38, x1 - 4, y0 + 50), fill=(232, 241, 255, 235))
        d.polygon([(x0 + 27, y0 + 5), (x0 + 37, y0 + 5),
                   (x0 + 34, y0 + 39), (x0 + 30, y0 + 39)], fill=(245, 248, 255, 230))
    elif name == "jenny_beach":
        d.line((x0 + 7, y0 + 15, x1 - 7, y0 + 15), fill=accent + (255,), width=5)
        d.arc((x0 + 9, y0 + 6, x1 - 9, y0 + 30), 0, 180, fill=(255, 241, 202, 255), width=2)
    elif name == "jenny_boss":
        d.polygon([(x0 + 26, y0 + 4), (x0 + 38, y0 + 4), (x0 + 32, y0 + 45)],
                  fill=(190, 45, 59, 255))
        d.line((x0 + 25, y0 + 4, x0 + 32, y0 + 45, x0 + 39, y0 + 4),
               fill=(255, 224, 196, 255), width=2)
    else:
        d.arc((x0 + 8, y0 + 3, x1 - 8, y0 + 28), 0, 180, fill=(255, 220, 236, 255), width=3)
        d.line((x0 + 8, y0 + 40, x1 - 8, y0 + 40), fill=(255, 210, 232, 255), width=3)

    # Supersampling creates smooth outlines and non-pixelated gradients.
    im = im.resize((1024, 1024), Image.Resampling.LANCZOS)
    im = im.resize((256, 256), Image.Resampling.LANCZOS)
    im.save(OUT / (name + ".png"), optimize=True)

for name, palette in PALETTES.items():
    build(name, palette)
