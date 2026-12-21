"""Erzeugt die Vektor-Ebenen des DSA-Metrik-Launcher-Icons (Abakus auf Messraster).

Aufruf: python3 tools/icon/gen_icons.py app/src/main/res tools/icon

Alle Koordinaten im 108x108-Raster der Adaptive Icons; die sichere Zone ist ein
Kreis mit Radius 33 um (54, 54). Der Abakus (Rahmen 42 x 48) bleibt mit seiner
halben Diagonale von knapp 32 darin, auch gedreht.
"""
import os
import sys

C = 54.0  # Mittelpunkt
TILT = -8  # Drehung des Abakus in Grad

# Rahmen
FRAME_W, FRAME_H, FRAME_T = 42.0, 48.0, 4.2
LEFT, TOP = C - FRAME_W / 2, C - FRAME_H / 2
RIGHT, BOTTOM = C + FRAME_W / 2, C + FRAME_H / 2
IN_LEFT, IN_TOP = LEFT + FRAME_T, TOP + FRAME_T
IN_RIGHT, IN_BOTTOM = RIGHT - FRAME_T, BOTTOM - FRAME_T

# Stangen und Perlen (russischer Abakus: 10 Perlen, die 5. und 6. dunkel)
RODS = 7
BEADS = 10
BEAD_RX, BEAD_RY, BEAD_STEP = 1.35, 1.95, 2.9
DARK = (4, 5)
# Anzahl der nach links geschobenen Perlen je Stange (Rest liegt rechts)
LEFT_COUNTS = (7, 3, 10, 5, 0, 8, 4)


def f(v):
    return f"{v:.2f}".rstrip("0").rstrip(".")


def rect(x1, y1, x2, y2):
    return f"M{f(x1)},{f(y1)} H{f(x2)} V{f(y2)} H{f(x1)} Z"


def ellipse(cx, cy, rx, ry):
    return (f"M{f(cx - rx)},{f(cy)} a{f(rx)},{f(ry)} 0 1,0 {f(2 * rx)},0 "
            f"a{f(rx)},{f(ry)} 0 1,0 {f(-2 * rx)},0 Z")


def linear(x1, y1, x2, y2, stops):
    items = "".join(f'\n                <item android:offset="{o}" android:color="{c}"/>' for o, c in stops)
    return (f'\n        <aapt:attr name="android:fillColor">'
            f'\n            <gradient android:type="linear" android:startX="{f(x1)}" android:startY="{f(y1)}"'
            f' android:endX="{f(x2)}" android:endY="{f(y2)}">{items}'
            f'\n            </gradient>\n        </aapt:attr>')


def path(d, fill=None, gradient=None, stroke=None, width=None, even_odd=False):
    attrs = [f'android:pathData="{d}"']
    if fill:
        attrs.append(f'android:fillColor="{fill}"')
    if stroke:
        attrs.append(f'android:strokeColor="{stroke}"')
        attrs.append(f'android:strokeWidth="{f(width)}"')
    if even_odd:
        attrs.append('android:fillType="evenOdd"')
    a = "\n        ".join(attrs)
    if gradient:
        return f"    <path\n        {a}>{gradient}\n    </path>\n"
    return f"    <path\n        {a} />\n"


def indent(s, n=4):
    return "".join(" " * n + line + "\n" if line else "\n" for line in s.splitlines())


def group(body, rotation=0, scale=1, translate_y=0):
    attrs = ['android:pivotX="54"', 'android:pivotY="54"']
    if rotation:
        attrs.append(f'android:rotation="{rotation}"')
    if scale != 1:
        attrs += [f'android:scaleX="{scale}"', f'android:scaleY="{scale}"']
    if translate_y:
        attrs.append(f'android:translateY="{translate_y}"')
    a = "\n        ".join(attrs)
    return f"    <group\n        {a}>\n{indent(body)}    </group>\n"


# ---------------------------------------------------------------- Geometrie

def rod_y(i):
    return IN_TOP + (IN_BOTTOM - IN_TOP) * (i + 1) / (RODS + 1)


def bead_positions():
    """Liefert (x, y, dunkel) für alle Perlen."""
    span = IN_RIGHT - IN_LEFT
    margin = (span - BEADS * BEAD_STEP - 4.0) / 2  # 4.0 = Lücke zum Verschieben
    out = []
    for r, left in enumerate(LEFT_COUNTS):
        y = rod_y(r)
        for b in range(BEADS):
            x = IN_LEFT + margin + BEAD_STEP / 2 + b * BEAD_STEP + (0 if b < left else 4.0)
            out.append((x, y, b in DARK))
    return out


def beads_path(dark, dx=0.0, dy=0.0, rx=BEAD_RX, ry=BEAD_RY):
    return " ".join(ellipse(x + dx, y + dy, rx, ry) for x, y, d in bead_positions() if d == dark)


def frame_path():
    return rect(LEFT, TOP, RIGHT, BOTTOM) + " " + rect(IN_LEFT, IN_TOP, IN_RIGHT, IN_BOTTOM)


def abacus(mono=False):
    if mono:
        c = "#FFFFFFFF"
        all_beads = beads_path(False) + " " + beads_path(True)
        rods = " ".join(rect(IN_LEFT, rod_y(i) - 0.3, IN_RIGHT, rod_y(i) + 0.3) for i in range(RODS))
        return group(path(frame_path(), fill=c, even_odd=True)
                     + path(rods, fill=c)
                     + path(all_beads, fill=c), rotation=TILT)
    rods = " ".join(f"M{f(IN_LEFT)},{f(rod_y(i))} H{f(IN_RIGHT)}" for i in range(RODS))
    body = (
        # weicher Schatten
        path(rect(LEFT + 0.8, TOP + 1.8, RIGHT + 0.8, BOTTOM + 1.8), fill="#40000000")
        # helle Innenfläche
        + path(rect(IN_LEFT, IN_TOP, IN_RIGHT, IN_BOTTOM),
               gradient=linear(IN_LEFT, IN_TOP, IN_RIGHT, IN_BOTTOM, [(0, "#FFFFFDF8"), (1, "#FFE9E2D4")]))
        + path(rods, stroke="#FF8D8D8D", width=0.45)
        # Perlen: Grundfarbe, Schatten unten, Glanzlicht oben links
        + path(beads_path(False), fill="#FFD8C29A")
        + path(beads_path(False, 0.25, 0.55, BEAD_RX * 0.8, BEAD_RY * 0.7), fill="#FFB89C6C")
        + path(beads_path(False, -0.35, -0.6, BEAD_RX * 0.55, BEAD_RY * 0.45), fill="#FFFBF3E2")
        + path(beads_path(True), fill="#FF262422")
        + path(beads_path(True, -0.35, -0.6, BEAD_RX * 0.5, BEAD_RY * 0.4), fill="#FF77716B")
        # Holzrahmen mit innerer Schattenkante
        + path(frame_path(), even_odd=True,
               gradient=linear(LEFT, TOP, RIGHT, BOTTOM,
                               [(0, "#FFF0A35A"), (0.45, "#FFCF6E28"), (1, "#FF94440F")]))
        + path(rect(IN_LEFT, IN_TOP, IN_RIGHT, IN_BOTTOM), stroke="#66401A04", width=0.7)
        + path(rect(LEFT + 0.35, TOP + 0.35, RIGHT - 0.35, BOTTOM - 0.35), stroke="#55FFE0B8", width=0.7)
    )
    return group(body, rotation=TILT)


def grid(clip=None):
    """Hintergrund: Petrol mit feinem Messraster."""
    body = path(rect(0, 0, 108, 108),
                gradient=linear(0, 0, 108, 108, [(0, "#FF2C6E73"), (0.55, "#FF1D4E55"), (1, "#FF10323A")]))
    minor = " ".join([f"M{f(v)},0 V108" for v in range(0, 109, 6)] + [f"M0,{f(v)} H108" for v in range(0, 109, 6)])
    major = " ".join([f"M{f(v)},0 V108" for v in range(0, 109, 18)] + [f"M0,{f(v)} H108" for v in range(0, 109, 18)])
    inner = body + path(minor, stroke="#14FFFFFF", width=0.4) + path(major, stroke="#26FFFFFF", width=0.7)
    if clip:
        return f'    <group>\n        <clip-path android:pathData="{clip}" />\n{indent(inner)}    </group>\n'
    return inner


def vector(body, size_dp=108, gradients=True):
    ns = '\n    xmlns:aapt="http://schemas.android.com/aapt"' if gradients else ""
    return (f'<?xml version="1.0" encoding="utf-8"?>\n'
            f'<!-- Generiert von tools/icon/gen_icons.py: DSA-Metrik-Launcher-Icon (Abakus auf Messraster). -->\n'
            f'<vector xmlns:android="http://schemas.android.com/apk/res/android"{ns}\n'
            f'    android:width="{size_dp}dp"\n    android:height="{size_dp}dp"\n'
            f'    android:viewportWidth="108"\n    android:viewportHeight="108">\n'
            f'{body}</vector>\n')


ROUND_SQUARE = "M24,6 H84 A18,18 0 0 1 102,24 V84 A18,18 0 0 1 84,102 H24 A18,18 0 0 1 6,84 V24 A18,18 0 0 1 24,6 Z"


def main(res_dir, extra_dir):
    files = {
        os.path.join(res_dir, "drawable-v26", "ic_launcher_background.xml"): vector(grid()),
        os.path.join(res_dir, "drawable-v26", "ic_launcher_foreground.xml"): vector(abacus()),
        os.path.join(res_dir, "drawable-v26", "ic_launcher_monochrome.xml"): vector(abacus(mono=True), gradients=False),
        # Vorlagen für die PNG-Erzeugung (nicht Teil der App-Ressourcen)
        os.path.join(extra_dir, "ic_launcher_legacy.xml"): vector(
            group(path(ROUND_SQUARE, fill="#40000000"), translate_y=1.5)
            + grid(clip=ROUND_SQUARE)
            + group(abacus(), scale=1.3), size_dp=48),
        os.path.join(extra_dir, "ic_launcher_playstore.xml"): vector(
            grid() + group(abacus(), scale=1.35), size_dp=512),
    }
    for p, content in files.items():
        os.makedirs(os.path.dirname(p), exist_ok=True)
        with open(p, "w", encoding="utf-8") as fh:
            fh.write(content)
        print("geschrieben:", p)


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
