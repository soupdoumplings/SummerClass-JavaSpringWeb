document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.gallery-piece').forEach((piece, index) => {
    piece.style.transitionDelay = `${Math.min(index * 35, 350)}ms`;
    piece.style.opacity = '0';
    piece.style.transform = 'translateY(14px)';
    requestAnimationFrame(() => { piece.style.opacity = '1'; piece.style.transform = ''; });
  });
});
