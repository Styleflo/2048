import os
import subprocess

def compile_dot_files(base_directory):
    # Parcours tous les dossiers dans le répertoire de base
    for dirpath, dirnames, filenames in os.walk(base_directory):
        for dirname in dirnames:
            if dirname.startswith("Automaton"):
                automaton_dir = os.path.join(dirpath, dirname)
                dot_file_path = os.path.join(automaton_dir, f"{dirname}.dot")
                images_dir = os.path.join(automaton_dir, "images")

                # Vérifie si le fichier .dot existe
                if os.path.isfile(dot_file_path):
                    # Crée le dossier images s'il n'existe pas
                    os.makedirs(images_dir, exist_ok=True)

                    # Compile le fichier .dot en SVG
                    svg_output = os.path.join(images_dir, f"{dirname}.svg")
                    subprocess.run(["dot", "-Tsvg", dot_file_path, "-o", svg_output])

                    # Compile le fichier .dot en PNG
                    png_output = os.path.join(images_dir, f"{dirname}.png")
                    subprocess.run(["dot", "-Tpng", "-Gdpi=300", dot_file_path, "-o", png_output])

                    print(f"Fichiers SVG et PNG générés pour {dirname} dans {images_dir}")

def compile_latex(filename):
    """
    Compile un fichier LaTeX en PDF et nettoie les fichiers auxiliaires.
    """

    if not os.path.exists(f"{filename}.tex"):
        print(f"Erreur: {filename}.tex n'existe pas.")
        return

    # Commande pour compiler LaTeX
    try:
        print(f"Compilation de {filename}.tex...")
        subprocess.run(['pdflatex', '-interaction=nonstopmode', f"{filename}.tex"], check=True)
        print("Compilation réussie.")
    except subprocess.CalledProcessError:
        print(f"Erreur lors de la compilation de {filename}.tex.")
        return

    # Nettoyer les fichiers auxiliaires
    clean_auxiliary_files(filename)

def clean_auxiliary_files(filename):
    """
    Supprime les fichiers auxiliaires produits par LaTeX.
    """
    
    extensions_to_clean = ['aux', 'log', 'out', 'toc', 'lof', 'lot', 'fls', 'fdb_latexmk']
    
    for ext in extensions_to_clean:
        aux_file = f"{filename}.{ext}"
        if os.path.exists(aux_file):
            try:
                os.remove(aux_file)
                print(f"Fichier supprimé : {aux_file}")
            except OSError as e:
                print(f"Erreur lors de la suppression de {aux_file}: {e}")
    
    print("Nettoyage terminé.")

if __name__ == "__main__":
    base_directory = "."  # Remplacez par votre chemin de base
    compile_dot_files(base_directory)
    latex_filename = "Automaton" 
    compile_latex(latex_filename)
