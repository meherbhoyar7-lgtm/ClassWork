def easiest_robot():
    x, y = 1, 2  # start
    gx = int(input("Goal X: "))
    gy = int(input("Goal Y: "))

    print(f"Start at ({x},{y})")

    while x != gx or y != gy:
        if x < gx:
            x += 1
            print(f"Right to {x},{y}")
        elif x > gx:
            x -= 1
            print(f"Left to {x},{y}")
        elif y < gy:
            y += 1
            print(f"Down to {x},{y}")
        elif y > gy:
            y -= 1
            print(f"Up to {x},{y}")

    print("Done!")


