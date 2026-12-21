import java.util.Scanner;

public class RPGFighter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[][] classStats = {{90, 30}, {110, 25}, {150, 20}};
        String[] classNames = {"Warrior", "Mage", "Archer"};

        String[][] skillNames = {
            {"Power Slash", "Fury Slash", "World Slash"},
            {"Fireball", "Magic Missile", "Meteor Strike"},
            {"Piercing Arrow", "Arrow Rain", "Divine Shot"}
        };
        int[] skillDamages = {100, 400, 800};

        String[][] monsterNames = {
            {"Slime", "Goblin", "Wolf"},
            {"Skeleton", "Zombie", "Ghost"},
            {"Troll", "Golem", "Orc"}
        };
        double[][] monsterHps = {{20, 60, 100}, {100, 300, 400}, {400, 700, 800}};
        int[][] monsterDamages = {{10, 20, 30}, {30, 50, 70}, {80, 100, 120}};
        int[][] monsterExps = {{100, 200, 300}, {150, 250, 350}, {250, 350, 450}};
        int[][] monsterGolds = {{50, 100, 150}, {75, 125, 175}, {125, 175, 225}};

        String separator = "=======================================================================";

        System.out.println("=========================================================");
        System.out.println("===========  https://github.com/fairuzardion  ===========");
        System.out.println("=================== RPG Level Fighter ===================");
        System.out.println("=========================================================");

        System.out.print("Masukkan nama karakter: ");
        String heroName = scanner.nextLine().trim();
        System.out.println("Pilih kelas:");
        System.out.println("1. Warrior");
        System.out.println("2. Mage");
        System.out.println("3. Archer");
        System.out.print("Pilihan: ");
        String classInput = scanner.nextLine().trim();
        int classIndex = classInput.equals("1") ? 0 : classInput.equals("2") ? 1 : classInput.equals("3") ? 2 : -1;

        boolean gameOver = false;
        if (classIndex == -1) {
            System.out.println("pilihan kelas tidak ada!");
            gameOver = true;
            classIndex = 0;
        }

        String heroClass = classNames[classIndex];
        double heroMaxHp = classStats[classIndex][0];
        double heroHp = heroMaxHp;
        double heroAttack = classStats[classIndex][1];
        int heroLevel = 1;
        int heroExp = 0;
        int heroGold = 100;
        int skillLevel = 1;

        if (!gameOver) {
            System.out.println("=============================== Round 1 ===============================");
            System.out.println("Level " + heroLevel + " (" + heroClass + ")");
            System.out.println("HP: " + heroHp + "/" + heroMaxHp + " | Attack: " + heroAttack);
            System.out.println("EXP: " + heroExp + "/100 | Skill (lvl." + skillLevel + "): " + skillNames[classIndex][skillLevel - 1] + " | Gold: " + heroGold);
            System.out.println(separator);
            System.out.println("Daftar monster:");
            System.out.println("1. " + monsterNames[0][0] + " | HP: " + monsterHps[0][0] + " | Damage: " + monsterDamages[0][0] + " | EXP: " + monsterExps[0][0] + " | Gold: " + monsterGolds[0][0]);
            System.out.println("2. " + monsterNames[0][1] + " | HP: " + monsterHps[0][1] + " | Damage: " + monsterDamages[0][1] + " | EXP: " + monsterExps[0][1] + " | Gold: " + monsterGolds[0][1]);
            System.out.println("3. " + monsterNames[0][2] + " | HP: " + monsterHps[0][2] + " | Damage: " + monsterDamages[0][2] + " | EXP: " + monsterExps[0][2] + " | Gold: " + monsterGolds[0][2]);
            System.out.print("Siapa yang ingin kamu lawan: ");
            String monsterInput = scanner.nextLine().trim();
            int monsterIndex = monsterInput.equals("1") ? 0 : monsterInput.equals("2") ? 1 : monsterInput.equals("3") ? 2 : -1;
            if (monsterIndex == -1) {
                System.out.println("Tidak ada pilihan! Otomatis memilih monster 1");
                monsterIndex = 0;
            }

            System.out.print("Bagaimana Kamu ingin menyerang (Normal / Skill): ");
            String attackInput = scanner.nextLine().trim();
            boolean useSkill = attackInput.equalsIgnoreCase("skill");
            if (!useSkill && !attackInput.equalsIgnoreCase("normal")) {
                System.out.println("Tidak ada pilihan! Otomatis memilih serangan normal");
            }
            System.out.println(separator);

            String monsterName = monsterNames[0][monsterIndex];
            String attackName = useSkill ? skillNames[classIndex][skillLevel - 1] : "Normal Attack";
            double damage = useSkill ? skillDamages[skillLevel - 1] : heroAttack;
            double monsterHpLeft = monsterHps[0][monsterIndex] - damage;
            monsterHpLeft = monsterHpLeft < 0 ? 0 : monsterHpLeft;
            System.out.println("Menyerang " + monsterName + " dengan " + attackName + " | damage: " + damage);
            System.out.println(monsterName + " hp: " + monsterHpLeft + "/" + monsterHps[0][monsterIndex]);
            System.out.println(separator);

            if (monsterHpLeft <= 0) {
                System.out.println(heroClass + " " + heroName + " berhasil mengalahkan " + monsterName);
                System.out.println("Mendapat exp: " + monsterExps[0][monsterIndex] + " | gold: " + monsterGolds[0][monsterIndex]);
                int totalExp = heroExp + monsterExps[0][monsterIndex];
                heroLevel = heroLevel + totalExp / 100;
                heroExp = totalExp % 100;
                heroGold = heroGold + monsterGolds[0][monsterIndex];
                System.out.println(separator);
            } else {
                heroHp = heroHp - monsterDamages[0][monsterIndex];
                heroHp = heroHp < 0 ? 0 : heroHp;
                System.out.println(monsterName + " menyerang " + heroName + " | damage: " + monsterDamages[0][monsterIndex]);
                System.out.println(heroClass + " " + heroName + " hp: " + heroHp + "/" + heroMaxHp);
                System.out.println(separator);
                if (heroHp <= 0) {
                    System.out.println(heroClass + " " + heroName + " gugur dikalahkan " + monsterName + ". GAME OVER!");
                    gameOver = true;
                } else {
                    System.out.println(heroClass + " " + heroName + " gagal mengalahkan " + monsterName);
                    System.out.println("Tidak mendapat exp dan gold");
                    System.out.println(separator);
                }
            }

            if (!gameOver) {
                System.out.println("Selesai Ronde 1");
                System.out.print("Sebelum lanjut ke ronde selanjutnya apakah anda ingin membeli/upgrade? (Hanya bisa membeli 1 barang) (Y/N): ");
                String buyInput = scanner.nextLine().trim();
                if (buyInput.equalsIgnoreCase("y")) {
                    int upgradeCost = skillLevel == 1 ? 100 : 200;
                    System.out.println("Gold kamu: " + heroGold);
                    System.out.println("ingin membeli/upgrade apa?");
                    System.out.println("1. Health Potion - HP pulih penuh (50 gold)");
                    System.out.println("2. Upgrade " + skillNames[classIndex][skillLevel - 1] + " --> " + skillNames[classIndex][skillLevel] + " (" + upgradeCost + " gold)");
                    System.out.println("3. Exp Potion (+100 Exp) (150 gold)");
                    System.out.println("4. Exit");
                    System.out.print("Masukan nomor item yang dibeli: ");
                    String itemInput = scanner.nextLine().trim();
                    if (itemInput.equals("1")) {
                        if (heroHp == heroMaxHp) {
                            System.out.println("HP sudah penuh, tidak jadi membeli");
                        } else if (heroGold < 50) {
                            System.out.println("Gold tidak cukup!");
                        } else {
                            heroGold = heroGold - 50;
                            System.out.println("Health point: " + heroHp + " --> " + heroMaxHp + " | sisa gold: " + heroGold);
                            heroHp = heroMaxHp;
                        }
                    } else if (itemInput.equals("2")) {
                        if (heroGold < upgradeCost) {
                            System.out.println("Gold tidak cukup!");
                        } else {
                            heroGold = heroGold - upgradeCost;
                            skillLevel = skillLevel + 1;
                            System.out.println("Skill naik ke level " + skillLevel + ": " + skillNames[classIndex][skillLevel - 1] + " | damage: " + skillDamages[skillLevel - 1] + " | sisa gold: " + heroGold);
                        }
                    } else if (itemInput.equals("3")) {
                        if (heroGold < 150) {
                            System.out.println("Gold tidak cukup!");
                        } else {
                            heroGold = heroGold - 150;
                            int totalExp = heroExp + 100;
                            heroLevel = heroLevel + totalExp / 100;
                            heroExp = totalExp % 100;
                            System.out.println("Exp bertambah 100 | Level " + heroLevel + " | EXP: " + heroExp + "/100 | sisa gold: " + heroGold);
                        }
                    } else {
                        System.out.println("Tidak jadi membeli apa-apa, lanjut ke ronde berikutnya");
                    }
                } else {
                    System.out.println("Tidak membeli apa-apa, lanjut ke ronde berikutnya");
                }
                System.out.println();
            }
        }

        if (!gameOver) {
            System.out.println("=============================== Round 2 ===============================");
            System.out.println("Level " + heroLevel + " (" + heroClass + ")");
            System.out.println("HP: " + heroHp + "/" + heroMaxHp + " | Attack: " + heroAttack);
            System.out.println("EXP: " + heroExp + "/100 | Skill (lvl." + skillLevel + "): " + skillNames[classIndex][skillLevel - 1] + " | Gold: " + heroGold);
            System.out.println(separator);
            System.out.println("Daftar monster:");
            System.out.println("1. " + monsterNames[1][0] + " | HP: " + monsterHps[1][0] + " | Damage: " + monsterDamages[1][0] + " | EXP: " + monsterExps[1][0] + " | Gold: " + monsterGolds[1][0]);
            System.out.println("2. " + monsterNames[1][1] + " | HP: " + monsterHps[1][1] + " | Damage: " + monsterDamages[1][1] + " | EXP: " + monsterExps[1][1] + " | Gold: " + monsterGolds[1][1]);
            System.out.println("3. " + monsterNames[1][2] + " | HP: " + monsterHps[1][2] + " | Damage: " + monsterDamages[1][2] + " | EXP: " + monsterExps[1][2] + " | Gold: " + monsterGolds[1][2]);
            System.out.print("Siapa yang ingin kamu lawan: ");
            String monsterInput = scanner.nextLine().trim();
            int monsterIndex = monsterInput.equals("1") ? 0 : monsterInput.equals("2") ? 1 : monsterInput.equals("3") ? 2 : -1;
            if (monsterIndex == -1) {
                System.out.println("Tidak ada pilihan! Otomatis memilih monster 1");
                monsterIndex = 0;
            }

            System.out.print("Bagaimana Kamu ingin menyerang (Normal / Skill): ");
            String attackInput = scanner.nextLine().trim();
            boolean useSkill = attackInput.equalsIgnoreCase("skill");
            if (!useSkill && !attackInput.equalsIgnoreCase("normal")) {
                System.out.println("Tidak ada pilihan! Otomatis memilih serangan normal");
            }
            System.out.println(separator);

            String monsterName = monsterNames[1][monsterIndex];
            String attackName = useSkill ? skillNames[classIndex][skillLevel - 1] : "Normal Attack";
            double damage = useSkill ? skillDamages[skillLevel - 1] : heroAttack;
            double monsterHpLeft = monsterHps[1][monsterIndex] - damage;
            monsterHpLeft = monsterHpLeft < 0 ? 0 : monsterHpLeft;
            System.out.println("Menyerang " + monsterName + " dengan " + attackName + " | damage: " + damage);
            System.out.println(monsterName + " hp: " + monsterHpLeft + "/" + monsterHps[1][monsterIndex]);
            System.out.println(separator);

            if (monsterHpLeft <= 0) {
                System.out.println(heroClass + " " + heroName + " berhasil mengalahkan " + monsterName);
                System.out.println("Mendapat exp: " + monsterExps[1][monsterIndex] + " | gold: " + monsterGolds[1][monsterIndex]);
                int totalExp = heroExp + monsterExps[1][monsterIndex];
                heroLevel = heroLevel + totalExp / 100;
                heroExp = totalExp % 100;
                heroGold = heroGold + monsterGolds[1][monsterIndex];
                System.out.println(separator);
            } else {
                heroHp = heroHp - monsterDamages[1][monsterIndex];
                heroHp = heroHp < 0 ? 0 : heroHp;
                System.out.println(monsterName + " menyerang " + heroName + " | damage: " + monsterDamages[1][monsterIndex]);
                System.out.println(heroClass + " " + heroName + " hp: " + heroHp + "/" + heroMaxHp);
                System.out.println(separator);
                if (heroHp <= 0) {
                    System.out.println(heroClass + " " + heroName + " gugur dikalahkan " + monsterName + ". GAME OVER!");
                    gameOver = true;
                } else {
                    System.out.println(heroClass + " " + heroName + " gagal mengalahkan " + monsterName);
                    System.out.println("Tidak mendapat exp dan gold");
                    System.out.println(separator);
                }
            }

            if (!gameOver) {
                System.out.println("Selesai Ronde 2");
                System.out.print("Sebelum lanjut ke ronde selanjutnya apakah anda ingin membeli/upgrade? (Hanya bisa membeli 1 barang) (Y/N): ");
                String buyInput = scanner.nextLine().trim();
                if (buyInput.equalsIgnoreCase("y")) {
                    int upgradeCost = skillLevel == 1 ? 100 : 200;
                    System.out.println("Gold kamu: " + heroGold);
                    System.out.println("ingin membeli/upgrade apa?");
                    System.out.println("1. Health Potion - HP pulih penuh (50 gold)");
                    System.out.println("2. Upgrade " + skillNames[classIndex][skillLevel - 1] + " --> " + skillNames[classIndex][skillLevel] + " (" + upgradeCost + " gold)");
                    System.out.println("3. Exp Potion (+200 Exp) (150 gold)");
                    System.out.println("4. Exit");
                    System.out.print("Masukan nomor item yang dibeli: ");
                    String itemInput = scanner.nextLine().trim();
                    if (itemInput.equals("1")) {
                        if (heroHp == heroMaxHp) {
                            System.out.println("HP sudah penuh, tidak jadi membeli");
                        } else if (heroGold < 50) {
                            System.out.println("Gold tidak cukup!");
                        } else {
                            heroGold = heroGold - 50;
                            System.out.println("Health point: " + heroHp + " --> " + heroMaxHp + " | sisa gold: " + heroGold);
                            heroHp = heroMaxHp;
                        }
                    } else if (itemInput.equals("2")) {
                        if (heroGold < upgradeCost) {
                            System.out.println("Gold tidak cukup!");
                        } else {
                            heroGold = heroGold - upgradeCost;
                            skillLevel = skillLevel + 1;
                            System.out.println("Skill naik ke level " + skillLevel + ": " + skillNames[classIndex][skillLevel - 1] + " | damage: " + skillDamages[skillLevel - 1] + " | sisa gold: " + heroGold);
                        }
                    } else if (itemInput.equals("3")) {
                        if (heroGold < 150) {
                            System.out.println("Gold tidak cukup!");
                        } else {
                            heroGold = heroGold - 150;
                            int totalExp = heroExp + 200;
                            heroLevel = heroLevel + totalExp / 100;
                            heroExp = totalExp % 100;
                            System.out.println("Exp bertambah 200 | Level " + heroLevel + " | EXP: " + heroExp + "/100 | sisa gold: " + heroGold);
                        }
                    } else {
                        System.out.println("Tidak jadi membeli apa-apa, lanjut ke ronde berikutnya");
                    }
                } else {
                    System.out.println("Tidak membeli apa-apa, lanjut ke ronde berikutnya");
                }
                System.out.println();
            }
        }

        if (!gameOver) {
            System.out.println("=============================== Round 3 ===============================");
            System.out.println("Level " + heroLevel + " (" + heroClass + ")");
            System.out.println("HP: " + heroHp + "/" + heroMaxHp + " | Attack: " + heroAttack);
            System.out.println("EXP: " + heroExp + "/100 | Skill (lvl." + skillLevel + "): " + skillNames[classIndex][skillLevel - 1] + " | Gold: " + heroGold);
            System.out.println(separator);
            System.out.println("Daftar monster:");
            System.out.println("1. " + monsterNames[2][0] + " | HP: " + monsterHps[2][0] + " | Damage: " + monsterDamages[2][0] + " | EXP: " + monsterExps[2][0] + " | Gold: " + monsterGolds[2][0]);
            System.out.println("2. " + monsterNames[2][1] + " | HP: " + monsterHps[2][1] + " | Damage: " + monsterDamages[2][1] + " | EXP: " + monsterExps[2][1] + " | Gold: " + monsterGolds[2][1]);
            System.out.println("3. " + monsterNames[2][2] + " | HP: " + monsterHps[2][2] + " | Damage: " + monsterDamages[2][2] + " | EXP: " + monsterExps[2][2] + " | Gold: " + monsterGolds[2][2]);
            System.out.print("Siapa yang ingin kamu lawan: ");
            String monsterInput = scanner.nextLine().trim();
            int monsterIndex = monsterInput.equals("1") ? 0 : monsterInput.equals("2") ? 1 : monsterInput.equals("3") ? 2 : -1;
            if (monsterIndex == -1) {
                System.out.println("Tidak ada pilihan! Otomatis memilih monster 1");
                monsterIndex = 0;
            }

            System.out.print("Bagaimana Kamu ingin menyerang (Normal / Skill): ");
            String attackInput = scanner.nextLine().trim();
            boolean useSkill = attackInput.equalsIgnoreCase("skill");
            if (!useSkill && !attackInput.equalsIgnoreCase("normal")) {
                System.out.println("Tidak ada pilihan! Otomatis memilih serangan normal");
            }
            System.out.println(separator);

            String monsterName = monsterNames[2][monsterIndex];
            String attackName = useSkill ? skillNames[classIndex][skillLevel - 1] : "Normal Attack";
            double damage = useSkill ? skillDamages[skillLevel - 1] : heroAttack;
            double monsterHpLeft = monsterHps[2][monsterIndex] - damage;
            monsterHpLeft = monsterHpLeft < 0 ? 0 : monsterHpLeft;
            System.out.println("Menyerang " + monsterName + " dengan " + attackName + " | damage: " + damage);
            System.out.println(monsterName + " hp: " + monsterHpLeft + "/" + monsterHps[2][monsterIndex]);
            System.out.println(separator);

            if (monsterHpLeft <= 0) {
                System.out.println(heroClass + " " + heroName + " berhasil mengalahkan " + monsterName);
                System.out.println("Mendapat exp: " + monsterExps[2][monsterIndex] + " | gold: " + monsterGolds[2][monsterIndex]);
                int totalExp = heroExp + monsterExps[2][monsterIndex];
                heroLevel = heroLevel + totalExp / 100;
                heroExp = totalExp % 100;
                heroGold = heroGold + monsterGolds[2][monsterIndex];
                System.out.println(separator);
            } else {
                heroHp = heroHp - monsterDamages[2][monsterIndex];
                heroHp = heroHp < 0 ? 0 : heroHp;
                System.out.println(monsterName + " menyerang " + heroName + " | damage: " + monsterDamages[2][monsterIndex]);
                System.out.println(heroClass + " " + heroName + " hp: " + heroHp + "/" + heroMaxHp);
                System.out.println(separator);
                if (heroHp <= 0) {
                    System.out.println(heroClass + " " + heroName + " gugur dikalahkan " + monsterName + ". GAME OVER!");
                    gameOver = true;
                } else {
                    System.out.println(heroClass + " " + heroName + " gagal mengalahkan " + monsterName);
                    System.out.println("Tidak mendapat exp dan gold");
                    System.out.println(separator);
                }
            }

            if (!gameOver) {
                System.out.println("Selesai Ronde 3");
                System.out.println(heroClass + " " + heroName + " | Level akhir: " + heroLevel + " | EXP: " + heroExp + "/100 | Gold: " + heroGold);
                System.out.println(heroLevel >= 10
                    ? "Congratulation! Kamu mencapai level " + heroLevel + ". VICTORY!"
                    : "FAILED! Level kamu hanya " + heroLevel + ". GAME OVER!");
            }
        }

        scanner.close();
    }
}
