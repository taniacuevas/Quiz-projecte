import java.util.Random;

public class QuestionBank {
    public static final String CAT_ADOPTION = "Adopció responsable i compromís";
    public static final String CAT_DAILY_CARE = "Cures diàries i benestar animal";
    public static final String CAT_HEALTH_SAFETY = "Salut, seguretat i prevenció";

    private static final Question[] ADOPTION_QUESTIONS = {
            new Question("Quin és el principal avantatge d'adoptar una mascota en un refugi en lloc de comprar-la?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Que sempre són cadells acabats de néixer.", false),
                    new Answer('B', "Salves una vida i dones una segona oportunitat a un animal que necessita una llar.", true),
                    new Answer('C', "Que no necessiten anar mai al veterinari.", false)
            }),
            new Question("Abans d'adoptar un gos o un gat, què és el més important que ha de fer tota la família?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Posar-se d'acord i assegurar-se que tenen temps, espai i diners per cuidar-lo tota la vida.", true),
                    new Answer('B', "Comprar moltes joguines de colors abans de parlar-ne.", false),
                    new Answer('C', "Triar només el que tingui el pèl més bonic a les fotos.", false)
            }),
            new Question("Aproximadament quants anys pot viure un gos o un gat ben cuidat?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Entre 2 i 4 anys.", false),
                    new Answer('B', "Exactament 5 anys.", false),
                    new Answer('C', "Entre 12 i 18 anys (o fins i tot més en el cas dels gats).", true)
            }),
            new Question("Per a què serveix el microxip obligatori que porten les mascotes?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Per saber quin menjar li agrada més.", false),
                    new Answer('B', "Per identificar l'animal i localitzar la seva família si es perd.", true),
                    new Answer('C', "Per fer servir el GPS des del telèfon mòbil en temps real.", false)
            }),
            new Question("Quan arriba a casa per primera vegada una mascota acabada d'adoptar, com hem d'actuar?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Convidar molts amics perquè hi juguin de cop.", false),
                    new Answer('B', "Renyar-la si té por i s'amaga sota el llit.", false),
                    new Answer('C', "Donar-li tranquil·litat, espai i temps perquè explori i s'adapti a poc a poc.", true)
            }),
            new Question("Què has de fer si marxes de vacances i no pots emportar-te la teva mascota?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Deixar-la a càrrec d'un familiar de confiança, un cuidador o una residència autoritzada.", true),
                    new Answer('B', "Deixar-la sola a casa amb molt de menjar per a tota la setmana.", false),
                    new Answer('C', "Deixar-la anar al camp perquè gaudeixi de la natura.", false)
            }),
            new Question("Per què és important esterilitzar o castrar els animals de companyia?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Perquè creixin el doble de ràpid.", false),
                    new Answer('B', "Per evitar ventrades no desitjades, reduir l'abandonament i prevenir malalties.", true),
                    new Answer('C', "Perquè no necessitin sortir a passejar.", false)
            }),
            new Question("Regalar un cadell per sorpresa per Nadal o per un aniversari és una bona idea?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Sí, perquè sempre fa molta il·lusió obrir una caixa amb un animal a dins.", false),
                    new Answer('B', "Sí, si el cadell porta un llaç vermell.", false),
                    new Answer('C', "No, perquè una mascota és un ésser viu i una responsabilitat de molts anys, no una joguina.", true)
            }),
            new Question("Què és una \"casa d'acollida\" en una protectora d'animals?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Una llar temporal que cuida un animal mentre troba una família definitiva.", true),
                    new Answer('B', "Una botiga on venen accessoris per a mascotes.", false),
                    new Answer('C', "Un hotel de luxe només per a gossos de raça.", false)
            }),
            new Question("Què vol dir que un animal adoptat tingui \"ansietat per separació\"?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Que no li agrada sortir al carrer a jugar.", false),
                    new Answer('B', "Que ho passa molt malament i s'estressa quan es queda sol a casa.", true),
                    new Answer('C', "Que té al·lèrgia a altres animals.", false)
            }),
            new Question("Si trobes un gos perdut al carrer amb collar, què és el primer que has de fer?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Quedar-te'l directament sense avisar ningú.", false),
                    new Answer('B', "Espantar-lo perquè torni sol a casa seva.", false),
                    new Answer('C', "Demanar ajuda a un adult per portar-lo a un veterinari o a la policia per llegir-li el microxip.", true)
            }),
            new Question("Quina despesa econòmica has de tenir sempre prevista quan adoptes una mascota?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Només el preu del collar i la corretja el primer dia.", false),
                    new Answer('B', "Alimentació de qualitat, vacunes, desparasitacions i imprevistos veterinaris.", true),
                    new Answer('C', "Cap, perquè adoptar és gratis per sempre.", false)
            }),
            new Question("Per què molts gossos adults o sèniors dels refugis són excel·lents mascotes?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Perquè ja no necessiten menjar ni beure aigua.", false),
                    new Answer('B', "Solen ser més tranquils, ja coneixen normes bàsiques i s'adapten molt bé a la llar.", true),
                    new Answer('C', "Perquè dormen les 24 hores del dia.", false)
            }),
            new Question("Què passa si adoptes un gos amb molta energia (com un Border Collie) i vius en un pis petit sense treure'l gairebé?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "S'avorrirà, acumularà estrès i pot trencar coses a casa per falta d'exercici.", true),
                    new Answer('B', "S'acostumarà en dos dies a no moure's del sofà.", false),
                    new Answer('C', "Aprendrà a mirar la televisió per entretenir-se.", false)
            }),
            new Question("Quin document se signa en adoptar en una protectora responsable?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Un tiquet de compra normal.", false),
                    new Answer('B', "Un permís per poder-lo vendre més endavant.", false),
                    new Answer('C', "Un contracte d'adopció on et compromets a cuidar-lo i a no abandonar-lo.", true)
            }),
            new Question("Quina és la millor manera de transportar un gat quan vas al veterinari?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "A coll pel carrer sense res.", false),
                    new Answer('B', "Dins d'un transportí segur i tancat per evitar que s'espanti i s'escapi.", true),
                    new Answer('C', "Lligat amb una corretja llarga al seient del cotxe.", false)
            }),
            new Question("Si un nen petit vol tenir una mascota, qui és el responsable final de cuidar-la?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "El mateix nen, encara que tingui 6 anys.", false),
                    new Answer('B', "El veí del costat.", false),
                    new Answer('C', "Els adults de la família, encara que el nen ajudi en tasques senzilles.", true)
            }),
            new Question("Què has de revisar a les finestres i balcons de casa teva abans d'adoptar un gat?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Instal·lar xarxes o proteccions per evitar que caigui al buit si intenta caçar un ocell.", true),
                    new Answer('B', "Deixar-les sempre obertes de bat a bat.", false),
                    new Answer('C', "Treure les cortines perquè no les mossegui.", false)
            }),
            new Question("Per què no s'ha de fomentar la cria particular sense control entre mascotes de coneguts?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Perquè els cadells neixen amb mal caràcter.", false),
                    new Answer('B', "Perquè ja hi ha milers d'animals abandonats als refugis esperant una llar.", true),
                    new Answer('C', "Perquè és il·legal tenir més d'un animal al món.", false)
            }),
            new Question("Quina és la regla dels \"3-3-3\" en l'adopció d'un gos?", CAT_ADOPTION, new Answer[]{
                    new Answer('A', "Donar-li 3 premis, 3 passejos i 3 banys al dia.", false),
                    new Answer('B', "Esperar 3 anys per posar-li nom.", false),
                    new Answer('C', "3 dies per baixar l'estrès inicial, 3 setmanes per aprendre rutines i 3 mesos per sentir-se a casa.", true)
            })
    };

    private static final Question[] DAILY_CARE_QUESTIONS = {
            new Question("Quin d'aquests aliments és altament tòxic i perillós per als gossos?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Pastanaga crua.", false),
                    new Answer('B', "Xocolata.", true),
                    new Answer('C', "Arròs blanc bullit.", false)
            }),
            new Question("Amb quina freqüència ha de tenir aigua neta i fresca disponible la teva mascota?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Tot el dia, les 24 hores.", true),
                    new Answer('B', "Només després de sortir a passejar.", false),
                    new Answer('C', "Un cop al matí i un altre a la nit.", false)
            }),
            new Question("Quan un gos mou la cua molt ràpid però té el cos rígid i les orelles cap enrere, què acostuma a significar?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Que està súper feliç i vol que l'abracin.", false),
                    new Answer('B', "Que està nerviós, insegur o en alerta.", true),
                    new Answer('C', "Que té molta gana.", false)
            }),
            new Question("Per què els gats necessiten tenir un rascador a casa?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Per jugar a fet i amagar.", false),
                    new Answer('B', "Per netejar-se els bigotis després de menjar.", false),
                    new Answer('C', "Per esmolar-se les ungles, estirar els músculs i marcar el territori sense fer malbé els mobles.", true)
            }),
            new Question("Què has de fer sempre al carrer quan el teu gos fa les seves necessitats?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Recollir-les amb una bossa i llençar-les a la paperera o al contenidor.", true),
                    new Answer('B', "Tapar-les amb una mica de terra o fulles.", false),
                    new Answer('C', "Deixar-les allà perquè serveixen d'adob.", false)
            }),
            new Question("Cada quant de temps cal revisar i netejar el sorral d'un gat?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Un cop al mes.", false),
                    new Answer('B', "Cada dia retirar els excrements i canviar la sorra regularment.", true),
                    new Answer('C', "Només quan faci mala olor des d'una altra habitació.", false)
            }),
            new Question("A l'estiu, com pots saber si l'asfalt del carrer està massa calent per als coixinets de les potes del teu gos?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Mirant si el cel està serè.", false),
                    new Answer('B', "Recolzant el dors de la mà a terra durant 5 segons; si et crema, a ell també.", true),
                    new Answer('C', "Tirant-hi una mica d'aigua per veure si surt fum.", false)
            }),
            new Question("Què vol dir que un gat pasti amb les potes del davant sobre una manta o sobre teu?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Que se sent segur, relaxat i molt a gust.", true),
                    new Answer('B', "Que està enfadat i vol atacar.", false),
                    new Answer('C', "Que té mal de panxa.", false)
            }),
            new Question("Per què no has de deixar mai un gos dins d'un cotxe tancat, ni tan sols 5 minuts amb la finestreta una mica abaixada?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Perquè pot tocar el clàxon i molestar.", false),
                    new Answer('B', "Perquè es pot marejar mirant per la finestra.", false),
                    new Answer('C', "Perquè la temperatura puja molt ràpid i pot patir un cop de calor mortal.", true)
            }),
            new Question("Per a què serveixen les desparasitacions internes i externes en gossos i gats?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Perquè el pèl els brilli més a les fotos.", false),
                    new Answer('B', "Per protegir-los de puces, paparres i cucs que transmeten malalties.", true),
                    new Answer('C', "Perquè bordin o miolin menys.", false)
            }),
            new Question("Què és l'\"enriquiment ambiental\" per a una mascota?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Comprar-li un collar amb pedres brillants.", false),
                    new Answer('B', "Oferir-li joguines interactives, amagatalls, olors i reptes mentals per evitar l'avorriment.", true),
                    new Answer('C', "Posar-li música clàssica a tot volum.", false)
            }),
            new Question("Quina és la millor manera d'educar un gos perquè aprengui una ordre nova?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Amb reforç positiu: premiant-lo amb carícies, joc o llaminadures quan ho fa bé.", true),
                    new Answer('B', "Cridant-li molt fort cada vegada que s'equivoca.", false),
                    new Answer('C', "Castigant-lo sense sopar.", false)
            }),
            new Question("Poden els gats menjar exclusivament pinso dissenyat per a gossos?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Sí, és exactament el mateix.", false),
                    new Answer('B', "Sí, si es barreja amb una mica de llet.", false),
                    new Answer('C', "No, perquè els gats necessiten nutrients essencials (com la taurina) que no porta el pinso de gos.", true)
            }),
            new Question("Què has de fer si el teu gos o gat deixa de menjar de sobte i està molt apagat durant més d'un dia?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Esperar una setmana a veure si li passa sol.", false),
                    new Answer('B', "Portar-lo al veterinari perquè el revisi.", true),
                    new Answer('C', "Donar-li medicaments d'humans que tinguis per casa.", false)
            }),
            new Question("Per què és important raspallar el pèl dels gossos i gats amb regularitat?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Només serveix per fer-los pentinats divertits.", false),
                    new Answer('B', "Elimina el pèl mort, evita nusos dolorosos i en gats prevé les boles de pèl a l'estómac.", true),
                    new Answer('C', "Fa que no necessitin banyar-se mai.", false)
            }),
            new Question("Quan un gos badaia o es llepa el musell sense tenir son ni menjar al davant, què ens comunica?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Senyals de calma: intenta rebaixar una situació que li resulta incòmoda o estressant.", true),
                    new Answer('B', "Que té ganes d'anar a dormir ja.", false),
                    new Answer('C', "Que vol beure aigua amb gas.", false)
            }),
            new Question("És bo donar llet de vaca normal als gats adults?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Sí, és la seva beguda preferida i els prova molt bé.", false),
                    new Answer('B', "No, la majoria són intolerants a la lactosa i els provoca diarrea i mal de panxa.", true),
                    new Answer('C', "Només si està molt freda de la nevera.", false)
            }),
            new Question("Per què és tan important l'olfacte durant els passejos d'un gos?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Perquè si no ensuma el terra no sap caminar recte.", false),
                    new Answer('B', "No és important, cal estirar la corretja perquè camini ràpid sense parar.", false),
                    new Answer('C', "Ensumar és la seva manera de llegir el món, comunicar-se i relaxar-se mentalment.", true)
            }),
            new Question("Què has d'evitar donar com a premi o joguina a un gos perquè es pot estellar i perforar-li l'estómac?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Ossos cuinats (especialment de pollastre o conill).", true),
                    new Answer('B', "Pilotes de goma resistents de la seva mida.", false),
                    new Answer('C', "Mossegadors de corda per a gossos.", false)
            }),
            new Question("Quan has de portar la teva mascota al veterinari encara que sembli estar completament sana?", CAT_DAILY_CARE, new Answer[]{
                    new Answer('A', "Mai, al veterinari només s'hi va si té una pota trencada.", false),
                    new Answer('B', "Com a mínim un cop l'any per a la revisió general i les vacunes de record.", true),
                    new Answer('C', "Només quan fa 10 anys.", false)
            })
    };

    private static final Question[] HEALTH_SAFETY_QUESTIONS = {
            new Question("A més de la xocolata, quin altre aliment comú a casa és molt tòxic per als gossos?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Raïm i panses.", true),
                    new Answer('B', "Poma sense llavors.", false),
                    new Answer('C', "Carbassa bullida.", false)
            }),
            new Question("Què has de fer si el teu gos o gat s'empassa un objecte petit (com un mitjó, una peça de joguina o un fil)?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Estirar fort si en treu el cap un tros per treure'l ràpid.", false),
                    new Answer('B', "Donar-li pa sec perquè l'empenyi cap avall.", false),
                    new Answer('C', "Trucar o anar d'urgència al veterinari sense intentar treure'l a la força.", true)
            }),
            new Question("Quina d'aquestes plantes d'interior o jardí és molt verinosa per als gats?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Herba gatera (catnip).", false),
                    new Answer('B', "Lliris (assutzenes).", true),
                    new Answer('C', "Bambú de la sort.", false)
            }),
            new Question("Per què és perillós deixar productes de neteja o medicaments a l'abast de les mascotes?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Poden llepar-los o mossegar els envasos i patir intoxicacions greus.", true),
                    new Answer('B', "Perquè els espatllen el sentit de l'olfacte per sempre.", false),
                    new Answer('C', "Perquè els fan al·lèrgia a les ungles.", false)
            }),
            new Question("Com has d'actuar si veus dos gossos barallant-se al parc?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Posar les mans al mig de les seves boques per separar-los.", false),
                    new Answer('B', "No posar-hi les mans; fer un soroll fort, tirar-los aigua o subjectar-los per les potes del darrere amb ajuda.", true),
                    new Answer('C', "Cridar molt a prop de les orelles mentre els abraces.", false)
            }),
            new Question("Què indica que un gos o gat pot estar patint un cop de calor?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Té les orelles molt fredes i busca ficar-se sota una manta.", false),
                    new Answer('B', "Panteix excessiu, genives molt vermelles, debilitat i dificultat per caminar.", true),
                    new Answer('C', "Esternuda tres vegades seguides i es queda adormit.", false)
            }),
            new Question("Si la teva mascota pateix un cop de calor, què és el primer que has de fer mentre vas al veterinari?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Portar-la a l'ombra, oferir-li aigua fresca (sense obligar-la) i mullar-li el coll, les aixelles i les potes amb aigua tèbia (no gelada).", true),
                    new Answer('B', "Ficar-la de cop en una banyera plena de glaçons.", false),
                    new Answer('C', "Tapar-la amb una tovallola seca perquè suï.", false)
            }),
            new Question("Per què és important revisar les orelles i potes del teu gos després de passejar pel camp a la primavera o a l'estiu?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Per veure si s'ha tacat de fang.", false),
                    new Answer('B', "Per comprovar si li han crescut les ungles durant el passeig.", false),
                    new Answer('C', "Per detectar paparres o espigues clavades que poden causar infeccions.", true)
            }),
            new Question("Què són les \"espigues\" i per què són perilloses per als gossos?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Llavors seques amb forma de fletxa que es poden clavar a la pell, oïdes, nas o potes i anar avançant cap endins.", true),
                    new Answer('B', "Un tipus de flor que fa molt mala olor.", false),
                    new Answer('C', "Insectes que viuen als bassals.", false)
            }),
            new Question("Quan s'ha de posar la primera vacuna a un cadell?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "El mateix dia que neix.", false),
                    new Answer('B', "A partir de les 6 a 8 setmanes de vida, seguint el calendari que marqui el veterinari.", true),
                    new Answer('C', "Quan fa els 2 anys.", false)
            }),
            new Question("Per què no s'ha de treure a passejar pel carrer ni ajuntar amb gossos desconeguts un cadell que encara no té totes les vacunes?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Perquè encara no sap caminar amb corretja.", false),
                    new Answer('B', "Perquè el seu sistema immunitari encara no està protegit i es pot contagiar de malalties greus com el parvovirus.", true),
                    new Answer('C', "Perquè es cansa massa ràpid.", false)
            }),
            new Question("Què has de fer abans d'acariciar un gos desconegut que va passejant amb el seu amo?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Córrer cap a ell i fer-li una abraçada al coll.", false),
                    new Answer('B', "Demanar permís primer al seu amo i deixar que el gos ensumi la teva mà a poc a poc.", true),
                    new Answer('C', "Mirar-lo fixament als ulls des de molt a prop.", false)
            }),
            new Question("Per què els gats que surten a l'exterior tenen més riscos que els gats que viuen dins de casa?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Perquè a fora no troben llocs on dormir.", false),
                    new Answer('B', "Tenen més risc d'atropellaments, baralles amb altres animals, pèrdues i contagi de malalties.", true),
                    new Answer('C', "Perquè el sol els canvia el color del pèl.", false)
            }),
            new Question("Què és la leishmaniosi en els gossos i com es prevé?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Una malaltia greu transmesa per la picada d'un mosquit; es prevé amb collars o pipetes repel·lents i vacunes.", true),
                    new Answer('B', "Una al·lèrgia al pinso de pollastre que es cura amb banys.", false),
                    new Answer('C', "Un refredat comú a l'hivern.", false)
            }),
            new Question("On ha de viatjar un gos quan va en cotxe per complir la llei i evitar accidents?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Solt al seient del copilot mirant per la finestra.", false),
                    new Answer('B', "En transportí, amb arnès de doble enganxall al cinturó de seguretat o al maleter amb reixeta divisòria.", true),
                    new Answer('C', "A sobre de les cames del conductor.", false)
            }),
            new Question("Per què és important mantenir la higiene dental de gossos i gats?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Només perquè tinguin les dents blanques a les fotos.", false),
                    new Answer('B', "Per evitar el carrall, el mal alè, infeccions a les genives i la pèrdua de dents.", true),
                    new Answer('C', "Perquè si no els cauen els bigotis.", false)
            }),
            new Question("Què has de fer si trobes una ventrada de gatets acabats de néixer aparentment sols al carrer?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Esperar i observar des de lluny una estona per si la mare ha anat a buscar menjar abans de tocar-los.", true),
                    new Answer('B', "Portar-los corrents a banyar amb aigua i sabó.", false),
                    new Answer('C', "Donar-los trossos de carn crua immediatament.", false)
            }),
            new Question("Per què els focs artificials i petards són un problema greu per a moltes mascotes?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Perquè els molesten els llums de colors als ulls.", false),
                    new Answer('B', "Tenen una oïda molt més sensible que la nostra i el soroll els provoca pànic, tremolors i intents de fugida.", true),
                    new Answer('C', "Perquè el fum els dona ganes de bordar.", false)
            }),
            new Question("Què ha de portar sempre posat un gos quan surt a passejar al carrer?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Un abric de llana encara que sigui estiu.", false),
                    new Answer('B', "Collar o arnès ben ajustat, placa identificativa amb telèfon i la seva corretja.", true),
                    new Answer('C', "Un cascavell al coll.", false)
            }),
            new Question("Si la teva mascota necessita prendre un medicament receptat pel veterinari i al cap de dos dies ja sembla que està bé, què has de fer?", CAT_HEALTH_SAFETY, new Answer[]{
                    new Answer('A', "Deixar de donar-li per estalviar pastilles.", false),
                    new Answer('B', "Donar-li el doble de dosi l'últim dia.", false),
                    new Answer('C', "Completar tot el tractament durant els dies que va indicar el veterinari.", true)
            })
    };

    private Random random;

    public QuestionBank() {
        this.random = new Random();
    }

    public String[] getAvailableCategories() {
        return new String[]{CAT_ADOPTION, CAT_DAILY_CARE, CAT_HEALTH_SAFETY};
    }

    public Question[] getQuestionsByCategory(String category) {
        if (category.equalsIgnoreCase(CAT_ADOPTION)) {
            return ADOPTION_QUESTIONS;
        } else if (category.equalsIgnoreCase(CAT_DAILY_CARE)) {
            return DAILY_CARE_QUESTIONS;
        } else if (category.equalsIgnoreCase(CAT_HEALTH_SAFETY)) {
            return HEALTH_SAFETY_QUESTIONS;
        }
        return new Question[0];
    }

    public Question[] getRandomQuestions(String category, int count) {
        Question[] source = getQuestionsByCategory(category);
        Question[] selected = new Question[count];
        boolean[] used = new boolean[source.length];

        int added = 0;
        while (added < count) {
            int randomIndex = random.nextInt(source.length);
            if (!used[randomIndex]) {
                used[randomIndex] = true;
                selected[added] = source[randomIndex];
                added++;
            }
        }
        return selected;
    }
}
