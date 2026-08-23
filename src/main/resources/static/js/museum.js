document.addEventListener('DOMContentLoaded', () => {
  document.querySelectorAll('.gallery-piece').forEach((piece, index) => {
    piece.style.transitionDelay = `${Math.min(index * 35, 350)}ms`;
    piece.style.opacity = '0';
    piece.style.transform = 'translateY(14px)';
    requestAnimationFrame(() => { piece.style.opacity = '1'; piece.style.transform = ''; });
  });

  const featuredArt = document.querySelector('.home-hero-art img');
  const artCaption = document.querySelectorAll('.home-hero-art .art-caption span');
  const featuredWorks = [
    {
      src: '/art/great-wave.jpg',
      alt: 'The Great Wave off Kanagawa by Katsushika Hokusai',
      artist: 'Katsushika Hokusai',
      title: 'The Great Wave · c. 1831'
    },
    {
      src: '/art/starry-night.jpg',
      alt: 'The Starry Night by Vincent van Gogh',
      artist: 'Vincent van Gogh',
      title: 'The Starry Night · 1889'
    }
  ];

  if (featuredArt && artCaption.length === 2) {
    document.querySelectorAll('[data-art-switcher] .collection-card').forEach((card, index) => {
      const work = featuredWorks[index];
      if (!work) return;

      card.addEventListener('click', (event) => {
        event.preventDefault();
        featuredArt.src = work.src;
        featuredArt.alt = work.alt;
        artCaption[0].textContent = work.artist;
        artCaption[1].textContent = work.title;
      });
    });
  }
});
