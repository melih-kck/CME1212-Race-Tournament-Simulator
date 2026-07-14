import java.io.File;
import java.util.Scanner;



public class GameEngine
{
    public SingleLinkedListCar   cars;
    public SingleLinkedListTrack tracks;
    public SingleLinkedListLog   logs;

    public GameEngine()
    {
        cars   = new SingleLinkedListCar();
        tracks = new SingleLinkedListTrack();
        logs   = new SingleLinkedListLog();
    }

    public String repeat(String s, int n)
    {
        String result = "";
        for (int i = 0; i < n; i++)
        {
            result += s;
        }
        return result;
    }

    public String padRight(String s, int width)
    {
        if (s.length() >= width) return s;
        String result = s;
        for (int i = s.length(); i < width; i++)
        {
            result += " ";
        }
        return result;
    }

    public String formatPos(int pos)
    {
        if (pos < 10)
        {
            return "0" + pos;
        } else
        {
            return "" + pos;
        }
    }

    public File findDataFile(String fileName)
    {
        File file = new File(fileName);
        if (file.exists()) return file;

        file = new File("src/" + fileName);
        if (file.exists()) return file;

        file = new File("../" + fileName);
        if (file.exists()) return file;

        return null;
    }

    public boolean isHeaderLine(String line)
    {
        return line.startsWith("id");
    }


    public void loadDefaultCars()
    {
        cars.insertSorted(new Car(101, "Thunderbolt", 250, "Electric"));
        cars.insertSorted(new Car(102, "IronClad", 240, "Heavy"));
        cars.insertSorted(new Car(103, "BlazeRunner", 245, "Fire"));
        cars.insertSorted(new Car(104, "AquaDrift", 240, "Water"));
        cars.insertSorted(new Car(105, "TerraCrusher", 235, "Earth"));
        cars.insertSorted(new Car(106, "WindPhantom", 255, "Air"));
    }


    public void loadDefaultTracks()
    {
        tracks.insert(new Track(201, "Neon Circuit", "Electric", 20));
        tracks.insert(new Track(202, "Volcano Run", "Fire", 25));
        tracks.insert(new Track(203, "Ocean Drift", "Water", 15));
        tracks.insert(new Track(204, "Mountain Pass", "Earth", 10));
        tracks.insert(new Track(205, "Sky Highway", "Air", 30));
        tracks.insert(new Track(206, "Industrial Zone", "Heavy", 20));
    }

    public void loadCarsFromFile(File carFile) throws Exception
    {
        Scanner sc = new Scanner(carFile);
        while (sc.hasNextLine())
        {
            String line = sc.nextLine().trim();
            if (line.isEmpty() || isHeaderLine(line)) continue;
            parseCarLine(line);
        }
        sc.close();
    }

    public void parseCarLine(String line) throws Exception
    {
        if (line.indexOf(',') >= 0)
        {
            parseCsvCarLine(line);
        } else
        {
            parsePlainCarLine(line);
        }
    }

    public void parseCsvCarLine(String line) throws Exception
    {
        int c1 = line.indexOf(',');
        int c2 = line.indexOf(',', c1 + 1);
        int c3 = line.indexOf(',', c2 + 1);
        if (c1 < 0 || c2 < 0 || c3 < 0) throw new Exception("Invalid car row: " + line);

        int id = Integer.parseInt(line.substring(0, c1).trim());
        String nm = line.substring(c1 + 1, c2).trim();
        int c4 = line.indexOf(',', c3 + 1);

        if (c4 < 0)
        {
            int score = Integer.parseInt(line.substring(c2 + 1, c3).trim());
            String tp = line.substring(c3 + 1).trim();
            cars.insertSorted(new Car(id, nm, score, tp));
        } else
        {
            int c5 = line.indexOf(',', c4 + 1);
            if (c5 < 0) throw new Exception("Invalid car row: " + line);
            int power = Integer.parseInt(line.substring(c2 + 1, c3).trim());
            int ctrl = Integer.parseInt(line.substring(c3 + 1, c4).trim());
            int spd = Integer.parseInt(line.substring(c4 + 1, c5).trim());
            String tp = line.substring(c5 + 1).trim();
            cars.insertSorted(new Car(id, nm, power, ctrl, spd, tp));
        }
    }

    public void parsePlainCarLine(String line) throws Exception
    {
        Scanner sc = new Scanner(line);
        if (!sc.hasNextInt()) throw new Exception("Invalid car row: " + line);
        int id = sc.nextInt();
        if (!sc.hasNext()) throw new Exception("Invalid car row: " + line);
        String nm = sc.next();
        if (!sc.hasNextInt()) throw new Exception("Invalid car row: " + line);
        int score = sc.nextInt();
        if (!sc.hasNext()) throw new Exception("Invalid car row: " + line);
        String tp = sc.next();
        cars.insertSorted(new Car(id, nm, score, tp));
    }

    public void loadTracksFromFile(File trackFile) throws Exception
    {
        Scanner sc = new Scanner(trackFile);
        while (sc.hasNextLine())
        {
            String line = sc.nextLine().trim();
            if (line.isEmpty() || isHeaderLine(line)) continue;
            parseTrackLine(line);
        }
        sc.close();
    }

    public void parseTrackLine(String line) throws Exception
    {
        if (line.indexOf(',') >= 0)
        {
            parseCsvTrackLine(line);
        } else
        {
            parsePlainTrackLine(line);
        }
    }

    public void parseCsvTrackLine(String line) throws Exception
    {
        int c1 = line.indexOf(',');
        int c2 = line.indexOf(',', c1 + 1);
        int c3 = line.indexOf(',', c2 + 1);
        if (c1 < 0 || c2 < 0 || c3 < 0) throw new Exception("Invalid track row: " + line);

        int id = Integer.parseInt(line.substring(0, c1).trim());
        String nm = line.substring(c1 + 1, c2).trim();
        String tp = line.substring(c2 + 1, c3).trim();
        int c4 = line.indexOf(',', c3 + 1);

        if (c4 < 0)
        {
            int boost = Integer.parseInt(line.substring(c3 + 1).trim());
            tracks.insert(new Track(id, nm, tp, boost));
        } else
        {
            int diff = Integer.parseInt(line.substring(c3 + 1, c4).trim());
            int boost = Integer.parseInt(line.substring(c4 + 1).trim());
            tracks.insert(new Track(id, nm, tp, diff, boost));
        }
    }

    public void parsePlainTrackLine(String line) throws Exception
    {
        int boostStart = line.lastIndexOf(' ');
        if (boostStart < 0) throw new Exception("Invalid track row: " + line);
        int boost = Integer.parseInt(line.substring(boostStart + 1).trim());

        String beforeBoost = line.substring(0, boostStart).trim();
        int typeStart = beforeBoost.lastIndexOf(' ');
        if (typeStart < 0) throw new Exception("Invalid track row: " + line);
        String tp = beforeBoost.substring(typeStart + 1).trim();

        String beforeType = beforeBoost.substring(0, typeStart).trim();
        int idEnd = beforeType.indexOf(' ');
        if (idEnd < 0) throw new Exception("Invalid track row: " + line);
        int id = Integer.parseInt(beforeType.substring(0, idEnd).trim());
        String nm = beforeType.substring(idEnd + 1).trim();

        tracks.insert(new Track(id, nm, tp, boost));
    }


    public void loadData()
    {
        System.out.println("[1] SYSTEM INITIALIZATION");

        try
        {
            File carFile = findDataFile("cars.txt");
            if (carFile != null) loadCarsFromFile(carFile);
            else loadDefaultCars();

            int carCount = cars.getSize();
            if (carCount != 6) throw new Exception("CRITICAL ERROR: Expected 6 cars, found " + carCount + ".");
            System.out.println("  * Loading Car Data     ................................ [ OK ] " + carCount + " found");
        } catch (Exception e)
        {
            System.out.println("Error: " + e.getMessage());
            System.exit(1);
        }

        try
        {
            File trackFile = findDataFile("tracks.txt");
            if (trackFile != null) loadTracksFromFile(trackFile);
            else loadDefaultTracks();

            int trackCount = tracks.getSize();
            if (trackCount != 6) throw new Exception("CRITICAL ERROR: Expected 6 tracks, found " + trackCount + ".");
            System.out.println("  * Loading Track Data   ................................ [ OK ] " + trackCount + " found");
        } catch (Exception e)
        {
            System.out.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }


    public void displayCars()
    {
        System.out.println("\n[2] REGISTERED CARS (Ranked by Performance Score)");
        System.out.println("+-----+--------------+-------+----------+");
        System.out.println("| ID  | NAME         | SCORE | TYPE     |");
        System.out.println("+-----+--------------+-------+----------+");
        NodeCar n = cars.head;
        while (n != null)
        {
            Car c = n.data;
            System.out.println("| " + padRight(c.id + "", 3)
                    + " | " + padRight(c.name, 12)
                    + " | " + padRight(c.performanceScore + "", 5)
                    + " | " + padRight(c.type, 8) + " |");
            n = n.next;
        }
        System.out.println("+-----+--------------+-------+----------+");
    }


    public void displayCurrentTracks()
    {
        System.out.println("\n[3] CURRENT TRACK LIST");
        NodeTrack n = tracks.head;
        String line = "  ";
        boolean first = true;
        while (n != null)
        {
            if (!first) line += " -> ";
            line += n.data.name;
            first = false;
            n = n.next;
        }
        line += " -> [END]";
        System.out.println(line);
    }

    public int getMatchupBonus(String typeA, String typeB)
    {
        if (typeA.equals("Electric") && typeB.equals("Water"))    return 15;
        if (typeA.equals("Water")    && typeB.equals("Fire"))     return 15;
        if (typeA.equals("Fire")     && typeB.equals("Earth"))    return 15;
        if (typeA.equals("Earth")    && typeB.equals("Electric")) return 15;
        if (typeA.equals("Air")      && typeB.equals("Earth"))    return 10;
        if (typeA.equals("Heavy")    && typeB.equals("Air"))      return 10;
        return 0;
    }

    public Car getBestCarForComputer(SingleLinkedListCar availableCars, Car playerCar, Track track)
    {
        Car enemyCar = null;
        int topScore = -1;

        NodeCar curr = availableCars.head;
        while (curr != null)
        {
            int mBoost = getMatchupBonus(curr.data.type, playerCar.type);
            int tBoost = 0;
            if (curr.data.type.equals(track.type))
            {
                tBoost = track.boost;
            }
            
            int total  = curr.data.performanceScore + tBoost + mBoost;
            if (total > topScore)
            {
                topScore = total;
                enemyCar = curr.data;
            }
            curr = curr.next;
        }
        return enemyCar;
    }

    public Car chooseTieWinner(Car c1, Car c2, int c1Iterations, int c2Iterations,
                               int points1, int points2, NodeUnit pos1, NodeUnit pos2)
    {
        int visibleC1Score = Math.max(0, points1);
        int visibleC2Score = Math.max(0, points2);
        if (c1Iterations < c2Iterations) return c1;
        if (c2Iterations < c1Iterations) return c2;
        if (visibleC1Score > visibleC2Score) return c1;
        if (visibleC2Score > visibleC1Score) return c2;
        if (pos1.unitNumber > pos2.unitNumber) return c1;
        if (pos2.unitNumber > pos1.unitNumber) return c2;
        if (Math.random() < 0.5) return c1;
        return c2;
    }


    public Car playRace(String raceTitle, Car c1, Car c2, Track track)
    {

        DoubleLinkedListTrack raceTrack = new DoubleLinkedListTrack();

        NodeUnit pos1 = raceTrack.head;
        NodeUnit pos2 = raceTrack.head;

        int tBoost1 = 0;
        if (c1.type.equals(track.type))
        {
            tBoost1 = track.boost;
        }
        int points1 = c1.performanceScore + tBoost1 + getMatchupBonus(c1.type, c2.type);

        int tBoost2 = 0;
        if (c2.type.equals(track.type))
        {
            tBoost2 = track.boost;
        }
        int points2 = c2.performanceScore + tBoost2 + getMatchupBonus(c2.type, c1.type);


        RaceLogData logData = new RaceLogData();
        logData.title = raceTitle;
        logData.trackName = track.name;
        logData.matchup = c1.name + " vs " + c2.name;
        logData.c1Name = c1.name;
        logData.c2Name = c2.name;

        int boosts1 = 0;
        int boosts2 = 0;
        int c1Iterations = 0;
        int c2Iterations = 0;

        int colW = 44;
        String border = "+" + repeat("-", 7) + "+" + repeat("-", colW) + "+" + repeat("-", colW) + "+";
        System.out.println(border);
        System.out.println("| " + padRight("Step", 5)
                + " | " + padRight(c1.name, colW - 2)
                + " | " + padRight(c2.name, colW - 2) + " |");
        System.out.println(border);

        int step = 1;
        boolean raceOver = false;
        final int MAX_STEPS = 1000;

        while (!raceOver && step <= MAX_STEPS)
        {
            int moves1 = (int)(Math.random() * 3) + 1;
            int actualMoved1 = 0;
            int start1 = pos1.unitNumber;
            for (int i = 0; i < moves1; i++)
            {
                if (pos1.next != null)
                {
                    pos1 = pos1.next;
                    actualMoved1++;
                }
            }
            points1 -= actualMoved1 * 5;

            String c1Live = "Pos " + formatPos(start1) + " > " + formatPos(pos1.unitNumber);
            String c1Log  = "Pos " + formatPos(start1) + " -> " + formatPos(pos1.unitNumber);

            if (pos1.isResetTrap)
            {
                pos1 = raceTrack.head;
                points1 -= 5;
                c1Live += " (Reset Trap) > " + formatPos(pos1.unitNumber);
                c1Log  += " (Reset Trap) -> " + formatPos(pos1.unitNumber);
            } else if (pos1.teleportValue != 0)
            {
                int val = pos1.teleportValue;
                points1 -= 5;
                if (val > 0)
                {
                    boosts1++;
                    for (int i = 0; i < val; i++)
                    {
                        if (pos1.next != null) pos1 = pos1.next;
                    }
                    c1Live += " (Boost " + boosts1 + ") > " + formatPos(pos1.unitNumber);
                    c1Log  += " (Boost " + boosts1 + ") -> " + formatPos(pos1.unitNumber);
                } else
                {
                    int backwardMoves = Math.abs(val);
                    for (int i = 0; i < backwardMoves; i++)
                    {
                        if (pos1.prev != null) pos1 = pos1.prev;
                    }
                    c1Live += " (Trap) > " + formatPos(pos1.unitNumber);
                    c1Log  += " (Trap) -> " + formatPos(pos1.unitNumber);
                }
            }

            boolean p1Win = (pos1.next == null);
            if (p1Win)
            {
                c1Live += " (Winner)";
                c1Log  += " (Finish)";
            }
            if ((p1Win || points1 <= 0) && c1Iterations == 0)
            {
                c1Iterations = step;
            }

            int moves2 = (int)(Math.random() * 3) + 1;
            int actualMoved2 = 0;
            int start2 = pos2.unitNumber;
            for (int i = 0; i < moves2; i++)
            {
                if (pos2.next != null)
                {
                    pos2 = pos2.next;
                    actualMoved2++;
                }
            }
            points2 -= actualMoved2 * 5;

            String c2Live = "Pos " + formatPos(start2) + " > " + formatPos(pos2.unitNumber);
            String c2Log  = "Pos " + formatPos(start2) + " -> " + formatPos(pos2.unitNumber);

            if (pos2.isResetTrap)
            {
                pos2 = raceTrack.head;
                points2 -= 5;
                c2Live += " (Reset Trap) > " + formatPos(pos2.unitNumber);
                c2Log  += " (Reset Trap) -> " + formatPos(pos2.unitNumber);
            } else if (pos2.teleportValue != 0)
            {
                int val2 = pos2.teleportValue;
                points2 -= 5;
                if (val2 > 0)
                {
                    boosts2++;
                    for (int i = 0; i < val2; i++)
                    {
                        if (pos2.next != null) pos2 = pos2.next;
                    }
                    c2Live += " (Boost " + boosts2 + ") > " + formatPos(pos2.unitNumber);
                    c2Log  += " (Boost " + boosts2 + ") -> " + formatPos(pos2.unitNumber);
                } else
                {
                    int backMoves2 = Math.abs(val2);
                    for (int i = 0; i < backMoves2; i++)
                    {
                        if (pos2.prev != null) pos2 = pos2.prev;
                    }
                    c2Live += " (Trap) > " + formatPos(pos2.unitNumber);
                    c2Log  += " (Trap) -> " + formatPos(pos2.unitNumber);
                }
            }

            boolean p2Win = (pos2.next == null);
            if (p2Win)
            {
                c2Live += " (Winner)";
                c2Log  += " (Finish)";
            }
            if ((p2Win || points2 <= 0) && c2Iterations == 0)
            {
                c2Iterations = step;
            }

            System.out.println("| " + padRight(formatPos(step), 5)
                    + " | " + padRight(c1Live, colW - 2)
                    + " | " + padRight(c2Live, colW - 2) + " |");

            logData.historyList.insert(new StepData(step, c1Log, c2Log));

            if (p1Win || p2Win || points1 <= 0 || points2 <= 0)
            {
                raceOver = true;
            } else
            {
                step++;
            }
        }

        System.out.println(border);

        Car winnerCar;
        boolean c1Finished = (pos1.next == null);
        boolean c2Finished = (pos2.next == null);
        int finalStep = step;
        if (step > MAX_STEPS) finalStep = MAX_STEPS;
        if (c1Iterations == 0) c1Iterations = finalStep;
        if (c2Iterations == 0) c2Iterations = finalStep;

        if      (c1Finished && !c2Finished)   winnerCar = c1;
        else if (c2Finished && !c1Finished)   winnerCar = c2;
        else if (c1Finished && c2Finished)    winnerCar = chooseTieWinner(c1, c2, c1Iterations, c2Iterations, points1, points2, pos1, pos2);
        else if (points1 > 0 && points2 <= 0) winnerCar = c1;
        else if (points2 > 0 && points1 <= 0) winnerCar = c2;
        else winnerCar = chooseTieWinner(c1, c2, c1Iterations, c2Iterations, points1, points2, pos1, pos2);

        logData.winner = winnerCar.name;
        logData.c1FinalScore = Math.max(0, points1);
        logData.c1Iterations = c1Iterations;
        logData.c2FinalScore = Math.max(0, points2);
        logData.c2Iterations = c2Iterations;

        logs.insert(logData);

        int winnerIterations = (winnerCar.id == c1.id) ? c1Iterations : c2Iterations;
        System.out.println("\nResult: " + winnerCar.name + " wins in " + winnerIterations + " steps.");
        System.out.println("Status: [" + track.id + "] " + track.name + " is no longer available.");

        System.out.print("Remaining Tracks: ");
        if (tracks.head == null)
        {
            System.out.println("[NONE]");
        } else
        {
            NodeTrack t = tracks.head;
            boolean first = true;
            while (t != null)
            {
                if (!first) System.out.print(" -> ");
                System.out.print(t.data.name);
                first = false;
                t = t.next;
            }
            System.out.println(" -> [END]");
        }
        System.out.println();

        return winnerCar;
    }


    public void displayRaceLog()
    {
        System.out.println(repeat("=", 72));
        System.out.println("  RACE LOG");
        System.out.println(repeat("=", 72));

        NodeLog logNode = logs.head;
        int entry = 1;

        while (logNode != null)
        {
            RaceLogData rd = logNode.data;

            System.out.println("\n[ ENTRY " + entry + " ] " + rd.title);
            System.out.println("            Track: "   + rd.trackName);
            System.out.println("            Matchup: " + rd.matchup);
            System.out.println("            " + rd.c1Name + ": " + rd.c1FinalScore
                    + " performance points in " + rd.c1Iterations + " iterations");
            System.out.println("            " + rd.c2Name + ": " + rd.c2FinalScore
                    + " performance points in " + rd.c2Iterations + " iterations");
            System.out.println("            Winner: "  + rd.winner);
            System.out.println("    |");
            System.out.println("    V");

            int vsIdx = rd.matchup.indexOf(" vs ");
            String n1 = rd.matchup.substring(0, vsIdx);
            String n2 = rd.matchup.substring(vsIdx + 4);

            int logColW = 44;
            String logBorder = "-----+" + repeat("-", logColW + 1) + "+" + repeat("-", logColW);

            System.out.println("Step | " + padRight(n1, logColW - 1) + " | " + n2);
            System.out.println(logBorder);

            NodeStep stepNode = rd.historyList.head;
            int skipStart = -1;
            int skipEnd   = -1;

            while (stepNode != null)
            {
                StepData sd = stepNode.data;
                int stepNum = sd.stepNum;
                String c1Part = sd.c1Log;
                String c2Part = sd.c2Log;

                boolean hasSpecial = c1Part.contains("(") || c2Part.contains("(")
                        || stepNum == 1 || stepNode.next == null;

                if (!hasSpecial)
                {
                    if (skipStart == -1) skipStart = stepNum;
                    skipEnd = stepNum;
                } else
                {
                    if (skipStart != -1)
                    {
                        String skipMsg = "";
                        if (skipStart == skipEnd)
                        {
                            skipMsg = "[Step " + formatPos(skipStart) + " skipped]";
                        } else
                        {
                            skipMsg = "[Steps " + formatPos(skipStart) + "-" + formatPos(skipEnd) + " skipped]";
                        }
                        System.out.println(" ... | " + padRight(skipMsg, logColW - 1) + " | ...");
                        skipStart = -1;
                        skipEnd   = -1;
                    }
                    System.out.println(formatPos(stepNum) + "  | "
                            + padRight(c1Part, logColW - 1) + " | " + c2Part);
                }
                stepNode = stepNode.next;
            }

            if (skipStart != -1)
            {
                String skipMsg = "";
                if (skipStart == skipEnd)
                {
                    skipMsg = "[Step " + formatPos(skipStart) + " skipped]";
                } else
                {
                    skipMsg = "[Steps " + formatPos(skipStart) + "-" + formatPos(skipEnd) + " skipped]";
                }
                System.out.println(" ... | " + padRight(skipMsg, logColW - 1) + " | ...");
            }

            System.out.println(logBorder);
            System.out.println(repeat("=", 72));

            logNode = logNode.next;
            entry++;
        }
    }


    public void startTournament()
    {
        loadData();
        displayCars();
        displayCurrentTracks();

        Scanner scanner = new Scanner(System.in);

        System.out.println("\n-- Race 1a: Player vs Computer " + repeat("-", 42));
        System.out.println("[PRE-RACE SELECTION]");
        System.out.println("> Track Selection : Priority by selected Player");

        Track track1a = null;
        while (track1a == null)
        {
            System.out.print("  Enter Track ID: ");
            if (scanner.hasNextInt())
            {
                int id = scanner.nextInt();
                track1a = tracks.getById(id);
                if (track1a == null) System.out.println("  Error: Track ID not found. Try again.");
            } else
            {
                System.out.println("  Error: Invalid input. Enter a number.");
                scanner.next();
            }
        }

        Car playerCar = null;
        while (playerCar == null)
        {
            System.out.print("  Enter Car ID: ");
            if (scanner.hasNextInt())
            {
                int id = scanner.nextInt();
                playerCar = cars.getById(id);
                if (playerCar == null) System.out.println("  Error: Car ID not found. Try again.");
            } else
            {
                System.out.println("  Error: Invalid input. Enter a number.");
                scanner.next();
            }
        }
        cars.removeById(playerCar.id);

        Car compCar1a = getBestCarForComputer(cars, playerCar, track1a);
        cars.removeById(compCar1a.id);

        int compBonus1a = getMatchupBonus(compCar1a.type, playerCar.type);
        String compBonusText1a = "";
        if (compBonus1a > 0)
        {
            compBonusText1a = compCar1a.type + " vs " + playerCar.type + ": +" + compBonus1a;
        } else
        {
            compBonusText1a = compCar1a.type;
        }

        System.out.println("> Selected Track  : [" + track1a.id + "] " + track1a.name
                + " (" + track1a.type + " | Boost: +" + track1a.boost + ")");
        System.out.println("> Player Car      : [" + playerCar.id + "] " + playerCar.name
                + " (" + playerCar.type + " | Base: " + playerCar.performanceScore + ")");
        System.out.println("> Computer Car    : [" + compCar1a.id + "] " + compCar1a.name
                + " (" + compBonusText1a + ")");
        System.out.println("\n[RACE PROGRESS]");

        tracks.removeById(track1a.id);
        Car winner1a = playRace("Race 1a: Player vs Computer", playerCar, compCar1a, track1a);

        System.out.println("-- Race 1b: Computer vs Computer " + repeat("-", 40));
        System.out.println("[PRE-RACE SELECTION]");
        System.out.println("> Track Selection : Random Assignment");

        Track track1b = tracks.getAt((int)(Math.random() * tracks.getSize()));
        tracks.removeById(track1b.id);

        Car compCar1b = cars.getAt((int)(Math.random() * cars.getSize()));
        cars.removeById(compCar1b.id);

        Car compCar2b = cars.getAt((int)(Math.random() * cars.getSize()));
        cars.removeById(compCar2b.id);
        System.out.println("> Selected Track  : [" + track1b.id + "] " + track1b.name
                + " (" + track1b.type + " | Boost: +" + track1b.boost + ")");
        System.out.println("> Computer Car A  : [" + compCar1b.id + "] " + compCar1b.name
                + " (" + compCar1b.type + ")");
        System.out.println("> Computer Car B  : [" + compCar2b.id + "] " + compCar2b.name
                + " (" + compCar2b.type + ")");
        System.out.println("\n[RACE PROGRESS]");

        Car winner1b = playRace("Race 1b: Computer vs Computer", compCar1b, compCar2b, track1b);

        System.out.println(repeat("=", 72));
        System.out.println("  FINAL RACE");
        System.out.println(repeat("=", 72));
        System.out.println("\n-- " + winner1a.name + " vs " + winner1b.name + " " + repeat("-", 48));
        System.out.println("[PRE-RACE SELECTION]");

        Track finalTrack = null;

        if (winner1a.id == playerCar.id)
        {
            System.out.println("> Track Selection : Priority by Player (won Race 1a)");
            while (finalTrack == null)
            {
                System.out.print("  Enter Track ID for Final Race: ");
                if (scanner.hasNextInt())
                {
                    int id = scanner.nextInt();
                    finalTrack = tracks.getById(id);
                    if (finalTrack == null) System.out.println("  Error: Track ID not found. Try again.");
                } else
                {
                    System.out.println("  Error: Invalid input. Enter a number.");
                    scanner.next();
                }
            }
        } else
        {
            System.out.println("> Track Selection : Random Assignment");
            finalTrack = tracks.getAt((int)(Math.random() * tracks.getSize()));
        }
        tracks.removeById(finalTrack.id);

        System.out.println("> Selected Track  : [" + finalTrack.id + "] " + finalTrack.name
                + " (" + finalTrack.type + " | Boost: +" + finalTrack.boost + ")");
        System.out.println("\n[RACE PROGRESS]");

        playRace("Final Race", winner1a, winner1b, finalTrack);

        displayRaceLog();

        scanner.close();
    }
}
