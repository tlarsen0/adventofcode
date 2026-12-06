package org.tlarsen.adventofcode2026.day02.part1

import java.io.File

//TIP This is my code to calculation the answer to the AOC 2026, Day 2, Part 1.
// Compile, run, pass in the file as argument 0.
fun main(args: Array<String>) {
    println("AOC 2026, Day 2, Part 1 starting!!!!")
    println("Details of problem are here: https://adventofcode.com/2026/day/2")

    var waypoints = ""
    File(args[0]).forEachLine { line ->
        waypoints = line.trim()
    }

    var currentWaypoint = 'r'
    var distance = waypointNext('r', waypoints.first())
    var skipFirst = true

    for(nextStep in waypoints) {
        if(skipFirst) {
            skipFirst = false
            currentWaypoint = moveNext(currentWaypoint, distance)
            continue
        }
        val d = waypointNext(currentWaypoint, nextStep)
        distance += d
        currentWaypoint = moveNext(currentWaypoint, d)
    }
    println("Total distance: $distance")


    println("AOC 2026, Day 2, Part 1 completed!!!")
}

// Waypoint rotation:
// red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).

fun moveNext(currentWaypoint: Char, steps: Int): Char {
    if(currentWaypoint == 'r') {
        return moveFromR(steps)
    }
    if(currentWaypoint == 'o') {
        return moveFromO(steps)
    }
    if(currentWaypoint == 'y') {
        return moveFromY(steps)
    }
    if(currentWaypoint == 'g') {
        return moveFromG(steps)
    }
    if(currentWaypoint == 'b') {
        return moveFromB(steps)
    }
    if(currentWaypoint == 'v') {
        return moveFromV(steps)
    }

    return '*'
}

// Waypoint rotation:
// red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).
fun moveFromV(steps: Int): Char {
    if(steps == 1) {
        return 'r'
    }
    if(steps == 2) {
        return 'o'
    }
    if(steps == 3) {
        return 'y'
    }
    if(steps == 4) {
        return 'g'
    }
    if(steps == 5) {
        return 'b'
    }
    // steps == 0 or 6
    return 'v'
}

fun moveFromB(steps: Int): Char {
    if(steps == 1) {
        return 'v'
    }
    if(steps == 2) {
        return 'r'
    }
    if(steps == 3) {
        return 'o'
    }
    if(steps == 4) {
        return 'y'
    }
    if(steps == 5) {
        return 'g'
    }
    // step == 0 or 6
    return 'b'
}

fun moveFromG(steps: Int): Char {
    if(steps == 1) {
        return 'b'
    }
    if(steps == 2) {
        return 'v'
    }
    if(steps == 3) {
        return 'r'
    }
    if(steps == 4) {
        return 'o'
    }
    if(steps == 5) {
        return 'y'
    }
    // step == 0 or 6
    return 'g'
}

fun moveFromY(steps: Int): Char {
    if (steps == 1) {
        return 'g'
    }
    if (steps == 2) {
        return 'b'
    }
    if (steps == 3) {
        return 'v'
    }
    if (steps == 4) {
        return 'r'
    }
    if (steps == 5) {
        return 'o'
    }
    // step == 0 or 6
    return 'y'
}

fun moveFromO(steps: Int): Char {
    if(steps == 1) {
        return 'y'
    }
    if(steps == 2) {
        return 'g'
    }
    if(steps == 3) {
        return 'b'
    }
    if(steps == 4) {
        return 'v'
    }
    if(steps == 5) {
        return 'r'
    }
    // step == 0 or 6
    return 'o'
}

fun moveFromR(steps: Int): Char {
    if(steps == 1) {
        return 'o'
    }
    if(steps == 2) {
        return 'y'
    }
    if(steps == 3) {
        return 'g'
    }
    if(steps == 4) {
        return 'b'
    }
    if(steps == 5) {
        return 'v'
    }
    // step = 0 or 6
    return 'r'
}


fun waypointNext(currChar:Char, nextChar:Char) : Int {
    if(currChar == 'r') {
        return waypointR(nextChar)
    }
    if(currChar == 'o') {
        return waypointO(nextChar)
    }
    if(currChar == 'y') {
        return waypointY(nextChar)
    }
    if(currChar == 'g') {
        return waypointG(nextChar)
    }
    if(currChar == 'b') {
        return waypointB(nextChar)
    }
    if(currChar == 'v') {
        return waypointV(nextChar)
    }
    return 0
}

fun waypointR(nextChar: Char) : Int {
    if(nextChar == 'r') {
        return 6
    }
    if(nextChar == 'o') {
        return 1
    }
    if(nextChar == 'y') {
        return 2
    }
    if(nextChar == 'g') {
        return 3
    }
    if(nextChar == 'b') {
        return 4
    }
    if(nextChar == 'v') {
        return 5
    }
    return 0
}

fun waypointO(nextChar: Char) : Int {
    if(nextChar == 'o') {
        return 6
    }
    if(nextChar == 'y') {
        return 1
    }
    if(nextChar == 'g') {
        return 2
    }
    if(nextChar == 'b') {
        return 3
    }
    if(nextChar == 'v') {
        return 4
    }
    if(nextChar == 'r') {
        return 5
    }
    return 0
}

fun waypointY(nextChar: Char) : Int {
    if(nextChar == 'y') {
        return 6
    }
    if(nextChar == 'g') {
        return 1
    }
    if(nextChar == 'b') {
        return 2
    }
    if(nextChar == 'v') {
        return 3
    }
    if(nextChar == 'r') {
        return 4
    }
    if(nextChar == 'o') {
        return 5
    }
    return 0
}

fun waypointG(nextChar: Char) : Int {
    if(nextChar == 'g') {
        return 6
    }
    if(nextChar == 'b') {
        return 1
    }
    if(nextChar == 'v') {
        return 2
    }
    if(nextChar == 'r') {
        return 3
    }
    if(nextChar == 'o') {
        return 4
    }
    if(nextChar == 'y') {
        return 5
    }
    return 0
}

fun waypointB(nextChar: Char) : Int {
    if(nextChar == 'b') {
        return 6
    }
    if(nextChar == 'v') {
        return 1
    }
    if(nextChar == 'r') {
        return 2
    }
    if(nextChar == 'o') {
        return 3
    }
    if(nextChar == 'y') {
        return 4
    }
    if(nextChar == 'g') {
        return 5
    }
    return 0
}

fun waypointV(nextChar: Char) : Int {
    if(nextChar == 'v') {
        return 6
    }
    if(nextChar == 'r') {
        return 1
    }
    if(nextChar == 'o') {
        return 2
    }
    if(nextChar == 'y') {
        return 3
    }
    if(nextChar == 'g') {
        return 4
    }
    if(nextChar == 'b') {
        return 5
    }
    return 0
}